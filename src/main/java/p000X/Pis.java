package p000X;

/* loaded from: classes10.dex */
public enum Pis implements AnonymousClass088 {
    FLAT("flat"),
    EQUIRECTANGULAR("equirectangular"),
    CUBEMAP("cubemap"),
    ROTATED_CUBEMAP("rotated_cubemap"),
    BARREL("barrel"),
    /* JADX INFO: Fake field, exist only in values array */
    BARREL_SPLIT("barrel_split"),
    /* JADX INFO: Fake field, exist only in values array */
    CDS_BARREL("cds_barrel"),
    HALF_EQUIRECTANGULAR("half_equirectangular");

    public final String mValue;

    Pis(String str) {
        this.mValue = str;
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mValue;
    }
}
