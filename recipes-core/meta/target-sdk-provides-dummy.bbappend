# Allow the SDK population recipe to include coreutils binaries in SDK
# (which are normally not included for avoiding conflicts with host machine)
DUMMYPROVIDES:remove = "coreutils"
