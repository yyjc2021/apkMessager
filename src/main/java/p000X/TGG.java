package p000X;

/* loaded from: classes11.dex */
public final class TGG {
    public final int A00;

    public boolean equals(Object obj) {
        return (obj instanceof TGG) && this.A00 == ((TGG) obj).A00;
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        int i = this.A00;
        return i == 0 ? "Button" : i == 1 ? "Checkbox" : i == 2 ? "Switch" : i == 3 ? AbstractC22351AkC.A00(117) : i == 4 ? "Tab" : i == 5 ? "Image" : i == 6 ? "DropdownList" : i == 7 ? "Picker" : i == 8 ? "Carousel" : "Unknown";
    }
}
