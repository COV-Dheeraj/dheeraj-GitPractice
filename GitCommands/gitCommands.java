git checkout -b "branch_name" ---> This command creates a new branch with the specified name and switches to it.
git checkout "branch_name" ---> This command switches to the specified branch.
git add . ---> This command stages all the changes in the current directory for the next commit.
git commit -m "commit message" ---> This command commits the staged changes with a descriptive message.



git reset --soft HEAD~1 ---> This command undoes the last commit but keeps the changes staged for the next commit.
git reset --mixed HEAD~1 ---> This command undoes the last commit and unstages the changes, but keeps them in the working directory.
git reset --hard HEAD~1 ---> This command undoes the last commit and discards all changes in the working directory, effectively resetting the branch to the previous commit.

git fetch ---> This command retrieves the latest changes from the remote repository without merging them into the current branch.
git pull ---> This command fetches the latest changes from the remote repository and merges them into the current branch.

git push ---> This command uploads the local branch commits to the remote repository.

git stash ---> This command temporarily saves the changes in the working directory that are not yet staged, allowing you to switch branches without losing your work.
git stash pop ---> This command applies the most recent stashed changes back to the working directory and removes them from the stash list.
git stash apply ---> This command applies the most recent stashed changes back to the working directory without removing them from the stash list

git rebase main ---> This command rebases the current branch onto the main branch, applying the changes from the current branch on top of the main branch's history.
git push --force--with-lease ---> This command forcefully pushes the local branch to the remote repository, 
but only if the remote branch has not been updated since the last fetch. It helps prevent overwriting changes made by others.

