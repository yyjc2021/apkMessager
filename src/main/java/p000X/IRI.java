package p000X;

import com.facebook.common.callercontext.CallerContext;
import java.util.Map;

/* loaded from: classes8.dex */
public final class IRI extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("FDSIconButton");
    public final SY2 A00;
    public final EnumC40081Izv A01;
    public final I1L A02;
    public final EnumC39925Ix8 A03;
    public final EnumC40015Iye A04;
    public final C40711JPe A05;
    public final Integer A06;
    public final boolean A07;

    public IRI(SY2 sy2, EnumC40081Izv enumC40081Izv, I1L i1l, EnumC39925Ix8 enumC39925Ix8, EnumC40015Iye enumC40015Iye, C40711JPe c40711JPe, Integer num, boolean z) {
        C18O.A1N(sy2, 1, num);
        this.A00 = sy2;
        this.A03 = enumC39925Ix8;
        this.A04 = enumC40015Iye;
        this.A07 = z;
        this.A06 = num;
        this.A05 = c40711JPe;
        this.A01 = enumC40081Izv;
        this.A02 = i1l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x003b, code lost:
    
        if (r2.get(r1) != null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0044, code lost:
    
        if (r2.get(r3) != null) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long A05(IRI iri, AnonymousClass277 anonymousClass277) {
        C40802JTd c40802JTd;
        Map map;
        Object obj;
        C2H6 c2h6;
        I1L i1l = iri.A02;
        if (i1l != null && (c40802JTd = i1l.A00) != null && (map = c40802JTd.A04) != null) {
            if (map.get(anonymousClass277) != null) {
                obj = map.get(anonymousClass277);
                c2h6 = (C2H6) obj;
                if (c2h6 != null) {
                    return c2h6.A00;
                }
            } else if (anonymousClass277 == AnonymousClass277.TOP || anonymousClass277 == AnonymousClass277.BOTTOM) {
                AnonymousClass277 anonymousClass2772 = AnonymousClass277.VERTICAL;
                if (map.get(anonymousClass2772) == null) {
                    if (anonymousClass277 == AnonymousClass277.START || anonymousClass277 == AnonymousClass277.END) {
                        anonymousClass2772 = AnonymousClass277.HORIZONTAL;
                    }
                    anonymousClass277 = AnonymousClass277.ALL;
                }
                obj = map.get(anonymousClass2772);
                c2h6 = (C2H6) obj;
                if (c2h6 != null) {
                }
            }
        }
        return AbstractC165617oR.A04();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41797Jnk c41797JnkA0d = AbstractC36438HSt.A0d(c479229a);
        C03G c03gA0x = AbstractC22352AkD.A0x();
        return AbstractC36439HSu.A0S(new RunnableC43193Kab(c41797JnkA0d, this, c479229a, c03gA0x), "FDSIconButton", c03gA0x);
    }
}
