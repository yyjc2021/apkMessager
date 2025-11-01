package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JsV */
/* loaded from: classes8.dex */
public final class C41960JsV {
    public static final C41960JsV A00 = new C41960JsV();

    public static final int A00(InterfaceC44494Kxb interfaceC44494Kxb) {
        C42860KOi c42860KOi;
        String str;
        if (!(interfaceC44494Kxb instanceof C42860KOi)) {
            if (interfaceC44494Kxb instanceof KOZ) {
                return ((KOZ) interfaceC44494Kxb).A00.size() * 75;
            }
            if (interfaceC44494Kxb instanceof KOV) {
                str = ((KOV) interfaceC44494Kxb).A00.A00.A07;
                if (str == null) {
                    return 200;
                }
            } else {
                int iA00 = 0;
                if (interfaceC44494Kxb instanceof C42861KOj) {
                    Iterator it = ((C42861KOj) interfaceC44494Kxb).A00.iterator();
                    while (it.hasNext()) {
                        int iA002 = A00(C41901JrM.A00(it));
                        if (iA00 < iA002) {
                            iA00 = iA002;
                        }
                    }
                    return iA00;
                }
                if (interfaceC44494Kxb instanceof C42862KOk) {
                    Iterator it2 = ((C42862KOk) interfaceC44494Kxb).A00.iterator();
                    while (it2.hasNext()) {
                        iA00 += A00(C41901JrM.A00(it2));
                    }
                    return iA00;
                }
                if (interfaceC44494Kxb instanceof C42859KOh) {
                    str = ((C42859KOh) interfaceC44494Kxb).A00;
                } else {
                    if (!(interfaceC44494Kxb instanceof C42855KOd)) {
                        if (interfaceC44494Kxb instanceof KOX) {
                            return 400;
                        }
                        if ((interfaceC44494Kxb instanceof KOW) || (interfaceC44494Kxb instanceof C42857KOf) || (interfaceC44494Kxb instanceof C42863KOl)) {
                            return MapboxConstants.ANIMATION_DURATION;
                        }
                        if ((interfaceC44494Kxb instanceof KOa) || (interfaceC44494Kxb instanceof C42865KOn) || (interfaceC44494Kxb instanceof C42864KOm)) {
                            return 200;
                        }
                        if (interfaceC44494Kxb instanceof C159977eg) {
                            return 100;
                        }
                        if ((interfaceC44494Kxb instanceof KOc) || (interfaceC44494Kxb instanceof C42866KOo) || (interfaceC44494Kxb instanceof C159967ef) || (interfaceC44494Kxb instanceof KOT) || (interfaceC44494Kxb instanceof C42856KOe) || (interfaceC44494Kxb instanceof C159947ed) || (interfaceC44494Kxb instanceof KOb) || (interfaceC44494Kxb instanceof KOU) || (interfaceC44494Kxb instanceof KOY) || (interfaceC44494Kxb instanceof C42858KOg) || (interfaceC44494Kxb instanceof C159957ee)) {
                            return 0;
                        }
                        throw C18N.A16();
                    }
                    c42860KOi = ((C42855KOd) interfaceC44494Kxb).A01;
                }
            }
            return str.length();
        }
        c42860KOi = (C42860KOi) interfaceC44494Kxb;
        str = c42860KOi.A00.A00;
        return str.length();
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x008f, code lost:
    
        if (r4.isEmpty() != false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0091, code lost:
    
        r2 = new p000X.C42862KOk(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final AbstractC40103J0s A01(C41901JrM c41901JrM, int i, boolean z, boolean z2) {
        InterfaceC44494Kxb c42859KOh;
        boolean z3;
        AbstractC40103J0s abstractC40103J0sA01;
        InterfaceC44494Kxb interfaceC44494Kxb = c41901JrM.A00;
        if (!(interfaceC44494Kxb instanceof C42862KOk)) {
            if (!(interfaceC44494Kxb instanceof C42860KOi)) {
                if (interfaceC44494Kxb instanceof C42859KOh) {
                    J9N j9nA00 = AbstractC40485JGe.A00(((C42859KOh) interfaceC44494Kxb).A00, i, false);
                    String string = j9nA00.A00.toString();
                    boolean z4 = j9nA00.A01;
                    C24750yX.A0G(string, 1);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (z4) {
                        c42859KOh = new C42859KOh(string.toString());
                    }
                } else if (!(interfaceC44494Kxb instanceof KOZ) && !(interfaceC44494Kxb instanceof KOV) && !(interfaceC44494Kxb instanceof C42861KOj) && !(interfaceC44494Kxb instanceof KOX) && !(interfaceC44494Kxb instanceof KOW) && !(interfaceC44494Kxb instanceof C42857KOf) && !(interfaceC44494Kxb instanceof C42863KOl) && !(interfaceC44494Kxb instanceof KOa) && !(interfaceC44494Kxb instanceof C42865KOn) && !(interfaceC44494Kxb instanceof C42864KOm) && !(interfaceC44494Kxb instanceof C159977eg) && !(interfaceC44494Kxb instanceof KOc) && !(interfaceC44494Kxb instanceof C42866KOo) && !(interfaceC44494Kxb instanceof C159967ef) && !(interfaceC44494Kxb instanceof KOT) && !(interfaceC44494Kxb instanceof C42856KOe) && !(interfaceC44494Kxb instanceof C159947ed) && !(interfaceC44494Kxb instanceof KOb) && !(interfaceC44494Kxb instanceof KOU) && !(interfaceC44494Kxb instanceof C159957ee) && !(interfaceC44494Kxb instanceof KOY) && !(interfaceC44494Kxb instanceof C42858KOg) && !(interfaceC44494Kxb instanceof C42855KOd)) {
                    throw C18N.A16();
                }
                if (!z && !z2) {
                    return C39466IpV.A00;
                }
                return C39467IpW.A00;
            }
            C42860KOi c42860KOi = (C42860KOi) interfaceC44494Kxb;
            C24750yX.A0G(c42860KOi, 1);
            C42855KOd c42855KOd = new C42855KOd();
            c42855KOd.A01 = c42860KOi;
            c42855KOd.A00 = i;
            c42855KOd.A02 = c42860KOi.A01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42859KOh = c42855KOd;
            C41901JrM c41901JrM2 = new C41901JrM(c42859KOh);
            C39465IpU c39465IpU = new C39465IpU();
            c39465IpU.A00 = c41901JrM2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c39465IpU;
        }
        List list = ((C42862KOk) interfaceC44494Kxb).A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C41901JrM c41901JrM3 = (C41901JrM) it.next();
            int iA00 = A00(c41901JrM3.A00);
            int i3 = i - i2;
            if (iA00 <= i3) {
                arrayListA0t.add(c41901JrM3);
                i2 += iA00;
            } else {
                if (!z) {
                    z3 = false;
                    if (!arrayListA0t.isEmpty()) {
                    }
                    abstractC40103J0sA01 = A01(c41901JrM3, i3, z3, false);
                    if (!(abstractC40103J0sA01 instanceof C39465IpU)) {
                        c41901JrM3 = ((C39465IpU) abstractC40103J0sA01).A00;
                    } else if (!(abstractC40103J0sA01 instanceof C39466IpV)) {
                        if (!(abstractC40103J0sA01 instanceof C39467IpW)) {
                            throw C18N.A16();
                        }
                    }
                    arrayListA0t.add(c41901JrM3);
                }
                z3 = true;
                abstractC40103J0sA01 = A01(c41901JrM3, i3, z3, false);
                if (!(abstractC40103J0sA01 instanceof C39465IpU)) {
                }
                arrayListA0t.add(c41901JrM3);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0056, code lost:
    
        if (r4.isEmpty() == false) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C40977Ja7 A02(C40977Ja7 c40977Ja7, int i) {
        ArrayList arrayListA0v = AbstractC22355AkG.A0v(c40977Ja7, 0);
        List list = c40977Ja7.A03;
        int size = list.size();
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C41901JrM c41901JrM = (C41901JrM) it.next();
            int iA00 = A00(c41901JrM.A00);
            int i3 = i - i2;
            if (iA00 > i3) {
                AbstractC40103J0s abstractC40103J0sA01 = A01(c41901JrM, i3, !arrayListA0v.isEmpty(), size == 1);
                if (abstractC40103J0sA01 instanceof C39465IpU) {
                    c41901JrM = ((C39465IpU) abstractC40103J0sA01).A00;
                } else if (!(abstractC40103J0sA01 instanceof C39467IpW)) {
                    if (!(abstractC40103J0sA01 instanceof C39466IpV)) {
                        throw C18N.A16();
                    }
                }
                arrayListA0v.add(c41901JrM);
                return new C40977Ja7(c40977Ja7.A00, arrayListA0v, null, null);
            }
            arrayListA0v.add(c41901JrM);
            i2 += iA00;
        }
        return null;
    }
}
