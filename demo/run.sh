if [ $# -ne 3 ]; then
    echo "Usage: $0 <jpg_file_name> <x> <y>"
    exit 1
fi

jpg_file_name=$1
x=$2
y=$3

mvn clean compile exec:exec -Darg1="$1" -Darg2="$2" -Darg3="$3"