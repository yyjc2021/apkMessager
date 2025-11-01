package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STc, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class EnumC56719STc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56719STc[] A01;
    public static final EnumC56719STc A02;
    public static final EnumC56719STc A03;
    public static final EnumC56719STc A04;
    public static final EnumC56719STc A05;

    static {
        EnumC56719STc enumC56719STc = new EnumC56719STc() { // from class: X.S95
        };
        A02 = enumC56719STc;
        S97 s97 = new S97();
        A04 = s97;
        S96 s96 = new S96();
        A03 = s96;
        S98 s98 = new S98();
        A05 = s98;
        EnumC56719STc[] enumC56719STcArr = {enumC56719STc, s97, s96, s98};
        A01 = enumC56719STcArr;
        A00 = AbstractC269016z.A00(enumC56719STcArr);
    }

    public EnumC56719STc(String str, int i) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0015, code lost:
    
        return p000X.EnumC56719STc.A02;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r2 == 1.0f) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0024, code lost:
    
        if (r2 == 0.0f) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r2 == 1.0f) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC56719STc A00(float f) {
        if (!(this instanceof S98)) {
            if (this instanceof S97) {
                if (f != 0.0f) {
                }
                return A03;
            }
            if (this instanceof S96) {
            }
            return A04;
        }
        return this;
    }
}
