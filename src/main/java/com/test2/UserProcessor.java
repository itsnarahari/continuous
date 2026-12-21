package com.test2;

import java.util.*;

class User {
        private Integer id;
        private String name;
        private boolean active;
        public User(Integer id, String name, boolean active) {
            this.id = id;
            this.name = name;
            this.active = active;
        }
        public Integer getId() {
            return id;
        }
        public String getName() {
            return name;
        }
        public boolean isActive() {
            return active;
        }

        // Implementes equals and hashcode
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return active == user.active && Objects.equals(id, user.id) && Objects.equals(name, user.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, active);
    }
}
    public class UserProcessor {
        public static void main(String[] args) {
            List<User> users = new ArrayList<>();
            users.add(new User(101, "John", true));
            users.add(new User(101, "John", true)); // duplicate
            users.add(new User(102, null, true));
            users.add(new User(103, "Mary", false));
            users.add(new User(104, "David", true));
            // Store users by id
            Map<User, String> userMap = new HashMap<>();
            for (User user : users) {
                userMap.put(user, user.getName());
            }
            // Remove inactive users

            for (User user : users) {
                if (!user.isActive()) {
                    users.remove(user); // ConcurrentMoctidifcationException
                }
            }

            // This is how we can write to remove.
            Iterator<User> iterators = users.iterator();
            while (iterators.hasNext()){
                User user = iterators.next();
                if(!user.isActive()){
                    iterators.remove();
                }
            }


            // Print active user names
            for (User user : users) {
                // null check first
                if(user.getName()!=null){
                    System.out.println(user.getName().toUpperCase());
                }
            }
            // Lookup user
            User searchUser = new User(101, "John", true);
            if (userMap.containsKey(searchUser)) {
                System.out.println("User Found");
            } else {
                System.out.println("User Not Found");
            }
            System.out.println("Total Users In Map : " + userMap.size());
        }
    }
