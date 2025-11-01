package p000X;

/* loaded from: classes7.dex */
public final class FEj extends C79233mE {
    public static final long serialVersionUID = 1;
    public int type_;

    public FEj(int i, String str) {
        super(str);
        this.type_ = i;
    }

    public static FEj A00(Object obj) {
        return new FEj(6, AbstractC10760Rg.A0Z("Required field 'threadKey' was not present! Struct: ", obj.toString()));
    }

    public static FEj A01(Object obj, String str) {
        return new FEj(6, AbstractC10760Rg.A0Z(str, obj.toString()));
    }

    public static FEj A02(Object obj, String str) {
        return new FEj(6, AbstractC10760Rg.A0Z(str, obj.toString()));
    }

    public FEj() {
        this.type_ = 0;
    }
}
