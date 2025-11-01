package p000X;

/* loaded from: classes9.dex */
public enum ML1 implements InterfaceC50449OTe {
    ENTRY_POINT("entry_point"),
    INVOICE_TYPE("invoice_type"),
    IS_NOTES_PRESENT("is_notes_present"),
    NUM_ITEMS("num_items"),
    NUM_PHOTOS_ATTACHED("num_photos_attached"),
    PHOTO_TYPES("photo_types"),
    /* JADX INFO: Fake field, exist only in values array */
    NOTE("note");

    public String mString;

    ML1(String str) {
        this.mString = str;
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mString;
    }
}
