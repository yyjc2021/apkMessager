package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1gm */
/* loaded from: classes2.dex */
public final class C35881gm {
    public final /* synthetic */ C35871gl A00;

    public C35881gm(C35871gl c35871gl) {
        this.A00 = c35871gl;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x013f, code lost:
    
        if (r11.equals("MEMORIES") != false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0153, code lost:
    
        if (r11.equals(r0) == false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x019f, code lost:
    
        if (r11.equals(r0) == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x01db, code lost:
    
        if (r11.equals("CLOSECONNECTIONS") != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x020a, code lost:
    
        if (r11.equals("CLOSECONNECTIONS") != false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x0218, code lost:
    
        if (r11.equals(r0) == false) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Object obj, String str) {
        C35841gi c35841gi;
        C4A5 c4a5A01;
        long j;
        String str2;
        String str3;
        C0M4 c0m4;
        C4A5 c4a5A012;
        long j2;
        ListenableFuture listenableFutureA02;
        ImmutableList immutableListM411of;
        String str4;
        String str5;
        C24750yX.A0G(obj, 1);
        List list = (List) obj;
        C35871gl c35871gl = this.A00;
        if (((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c35871gl.A02.A00.get())).Ac4(72340009613725543L)) {
            List list2 = (List) c35871gl.A04.get(str);
            C24750yX.A0G(list, 1);
            if (C24750yX.areEqual(list2, list)) {
                return;
            }
            if (list2 == null || list2.isEmpty()) {
                if (list.isEmpty()) {
                    return;
                }
                if (list2 != null) {
                    if (!list2.isEmpty() && list2.size() == list.size()) {
                        ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                        int i = 0;
                        for (Object obj2 : list2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                AbstractC16250gj.A1L();
                            } else {
                                C56462fd c56462fd = (C56462fd) obj2;
                                C56462fd c56462fd2 = (C56462fd) list.get(i);
                                if (C24750yX.areEqual(c56462fd2, c56462fd) || (C24750yX.areEqual(c56462fd2.A00.A17, c56462fd.A00.A17) && C24750yX.areEqual(c56462fd2.A00(), c56462fd.A00()))) {
                                    arrayListA1R.add(C0Es.A00);
                                    i = i2;
                                } else {
                                    Map map = c35871gl.A04;
                                    map.put(str, list);
                                    c35841gi = c35871gl.A00;
                                    if (c35841gi == null) {
                                    }
                                }
                            }
                        }
                        return;
                    }
                    Map map2 = c35871gl.A04;
                    map2.put(str, list);
                    c35841gi = c35871gl.A00;
                    if (c35841gi == null) {
                        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map2);
                        C24750yX.A0C(immutableMapCopyOf);
                        C36491hr c36491hr = (C36491hr) c35841gi.A00.A03.A00.get();
                        if (immutableMapCopyOf.isEmpty()) {
                            return;
                        }
                        Collection collectionValues = immutableMapCopyOf.values();
                        C24750yX.A0C(collectionValues);
                        if (collectionValues.isEmpty()) {
                            return;
                        }
                        Iterator it = collectionValues.iterator();
                        while (it.hasNext()) {
                            if (!((List) it.next()).isEmpty()) {
                                C36531hv c36531hv = (C36531hv) c36491hr.A06.A00.get();
                                boolean z = c36491hr.A07.get();
                                if (C36531hv.A00(c36531hv)) {
                                    switch (str.hashCode()) {
                                        case -1303865872:
                                            if (str.equals("ACTIVENOW")) {
                                                c4a5A01 = C31991Xn.A01((C31991Xn) c36531hv.A01.A00.get());
                                                j = 72340009616871286L;
                                                if (((MobileConfigUnsafeContext) c4a5A01).Ac4(j)) {
                                                    if (!z) {
                                                        listenableFutureA02 = C36491hr.A02(c36491hr, immutableMapCopyOf, false);
                                                        break;
                                                    }
                                                }
                                                listenableFutureA02 = C36491hr.A01(c36491hr, immutableMapCopyOf, false);
                                                break;
                                            }
                                            throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Dual processing priority type not defined for ", str, '!'));
                                        case -1203932067:
                                            break;
                                        case 74471073:
                                            str2 = "NOTES";
                                            if (str.equals(str2)) {
                                                c0m4 = c36531hv.A01.A00;
                                                c4a5A012 = C31991Xn.A01((C31991Xn) c0m4.get());
                                                j2 = 72340009617788792L;
                                                if (!((MobileConfigUnsafeContext) c4a5A012).Ac4(j2)) {
                                                    c4a5A01 = C31991Xn.A01((C31991Xn) c0m4.get());
                                                    j = 72340009616936823L;
                                                    if (((MobileConfigUnsafeContext) c4a5A01).Ac4(j)) {
                                                    }
                                                    listenableFutureA02 = C36491hr.A01(c36491hr, immutableMapCopyOf, false);
                                                    break;
                                                }
                                                if (!z) {
                                                    listenableFutureA02 = C36491hr.A01(c36491hr, immutableMapCopyOf, false);
                                                }
                                            }
                                            throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Dual processing priority type not defined for ", str, '!'));
                                        case 145572191:
                                            str3 = "MEMORIES";
                                            break;
                                        case 1125056298:
                                            str3 = "UNREADREELS";
                                            break;
                                        case 1954611447:
                                            if (str.equals("MONTAGE")) {
                                                c0m4 = c36531hv.A01.A00;
                                                c4a5A012 = C31991Xn.A01((C31991Xn) c0m4.get());
                                                j2 = 72340009617854329L;
                                                if (!((MobileConfigUnsafeContext) c4a5A012).Ac4(j2)) {
                                                }
                                                if (!z) {
                                                }
                                            }
                                            throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Dual processing priority type not defined for ", str, '!'));
                                        case 2128298813:
                                            str2 = "NOTEPROMPTS";
                                            if (str.equals(str2)) {
                                            }
                                            throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Dual processing priority type not defined for ", str, '!'));
                                        default:
                                            throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Dual processing priority type not defined for ", str, '!'));
                                    }
                                } else {
                                    int iA08 = c36531hv.A02.get();
                                    if (iA08 == 2) {
                                        iA08 = C18N.A08(C31991Xn.A00(c36531hv.A01.A00), 72621484590826122L);
                                        switch (str.hashCode()) {
                                            case -1303865872:
                                                str4 = "ACTIVENOW";
                                                break;
                                            case -1203932067:
                                                break;
                                            case -277403783:
                                                str5 = "AINOTES";
                                                break;
                                            case 74471073:
                                                str5 = "NOTES";
                                                break;
                                            case 145572191:
                                                break;
                                            case 1125056298:
                                                str4 = "UNREADREELS";
                                                break;
                                            case 1954611447:
                                                str5 = "MONTAGE";
                                                break;
                                            case 2128298813:
                                                str5 = "NOTEPROMPTS";
                                                break;
                                            default:
                                                throw AnonymousClass001.A0L(AbstractC10760Rg.A0a("Dual processing priority type not defined for ", str, '!'));
                                        }
                                    } else {
                                        if (iA08 != 0) {
                                            if (iA08 != 1) {
                                                immutableListM411of = iA08 != 2 ? ImmutableList.m410of() : ImmutableList.m412of((Object) C36491hr.A02(c36491hr, immutableMapCopyOf, true), (Object) C36491hr.A01(c36491hr, immutableMapCopyOf, true));
                                                if (immutableListM411of != null) {
                                                    Iterator<E> it2 = immutableListM411of.iterator();
                                                    while (it2.hasNext()) {
                                                        ListenableFuture listenableFuture = (ListenableFuture) it2.next();
                                                        if (listenableFuture != null) {
                                                            C1E6.A0E(new C62922t0(c36491hr, 5), listenableFuture, C1E5.A01);
                                                        }
                                                    }
                                                    return;
                                                }
                                                C24750yX.A08();
                                            }
                                            listenableFutureA02 = C36491hr.A01(c36491hr, immutableMapCopyOf, false);
                                        }
                                        listenableFutureA02 = C36491hr.A02(c36491hr, immutableMapCopyOf, false);
                                    }
                                }
                                immutableListM411of = ImmutableList.m411of((Object) listenableFutureA02);
                                if (immutableListM411of != null) {
                                }
                                C24750yX.A08();
                            }
                        }
                        return;
                    }
                    C24750yX.A0O("callback");
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
