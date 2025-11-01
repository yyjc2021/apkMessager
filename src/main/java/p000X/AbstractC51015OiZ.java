package p000X;

/* renamed from: X.OiZ */
/* loaded from: classes10.dex */
public abstract class AbstractC51015OiZ extends C4K7 {
    public int A0J() {
        return ((C51723OzJ) this).A00.size();
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return A0J() > 0 ? Integer.MAX_VALUE : 0;
    }
}
