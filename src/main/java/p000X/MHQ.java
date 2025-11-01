package p000X;

/* loaded from: classes9.dex */
public enum MHQ {
    SEARCH_ITEM(true),
    SEARCH_ADD_ITEM(true),
    CART_ITEM(false),
    CART_CUSTOM_ITEM(false);

    public final boolean mSelectable;

    MHQ(boolean z) {
        this.mSelectable = z;
    }
}
