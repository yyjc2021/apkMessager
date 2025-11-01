package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import redex.C$StoreFenceHelper;

/* renamed from: X.1PD */
/* loaded from: classes2.dex */
public final class C1PD {
    public static final ImmutableList A0C = ImmutableList.m411of((Object) "HierarchicalSessionManagerListenerManager");
    public String A00;
    public String A03;
    public final C273418w A08 = C273318u.A00(65552);
    public final C273418w A07 = C273518x.A00(131141);
    public final C273418w A06 = C273518x.A00(65752);
    public final LinkedList A09 = new LinkedList();
    public final Map A0B = new HashMap();
    public final Map A0A = new HashMap();
    public final C1PE A05 = new AbstractC62972t5() { // from class: X.1PE
    };
    public final AbstractC62972t5 A04 = new C1PF(this);
    public List A02 = new ArrayList();
    public LinkedList A01 = new LinkedList();

    public static final C32I A00(Activity activity, C1PD c1pd, String str) {
        char[] cArr = C32I.A0O;
        C17980lP c17980lP = (C17980lP) C273418w.A0D(c1pd.A06);
        C24750yX.A0G(c17980lP, 3);
        Class<?> cls = activity.getClass();
        int iHashCode = activity.hashCode();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Intent intent = activity.getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("key_uri") : null;
        C24750yX.A0G(cls, 1);
        C32I c32i = new C32I();
        c32i.A06 = cls;
        c32i.A0D = str;
        c32i.A00 = iHashCode;
        c32i.A0C = stringExtra;
        c32i.A02 = c17980lP;
        c32i.A0G = C3DN.A00();
        c32i.A0K = AnonymousClass001.A0w();
        c32i.A0J = AnonymousClass001.A0w();
        c32i.A0H = AbstractC55732eM.A00(System.currentTimeMillis());
        c32i.A0M = FragmentActivity.class.isAssignableFrom(c32i.A06);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            c32i.A02((Fragment) it.next());
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32i.A0N = new C3GL(c1pd);
        String str2 = c32i.A0G;
        Map map = c1pd.A0A;
        synchronized (map) {
            map.put(str2, new WeakReference(activity));
        }
        return c32i;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.1PD) */
    public static final synchronized String A01(C1PD c1pd) {
        String str;
        C32I c32i;
        synchronized (c1pd) {
            LinkedList linkedList = c1pd.A09;
            str = null;
            if (!linkedList.isEmpty() && (c32i = (C32I) linkedList.getFirst()) != null) {
                str = c32i.A0G;
            }
        }
        return str;
    }

    private final synchronized List A02() {
        LinkedList linkedListA11;
        linkedListA11 = C18N.A11();
        Iterator itA0z = C18N.A0z(this.A09);
        while (itA0z.hasNext()) {
            C32I c32i = (C32I) C18N.A0o(itA0z);
            LinkedList linkedListA112 = C18N.A11();
            C32H c32h = c32i.A05;
            if (c32h != null) {
                while (true) {
                    C24750yX.A0F(c32h);
                    Map map = c32h.A0J;
                    if (map.size() != 1) {
                        break;
                    }
                    c32h = ((C32H[]) map.values().toArray(new C32H[0]))[0];
                    linkedListA112.addFirst(c32h);
                }
                C32H c32h2 = c32i.A05;
                do {
                    linkedListA112.add(c32h2);
                    C24750yX.A0F(c32h2);
                    Integer num = c32h2.A0H;
                    if (num != null) {
                        Map map2 = c32i.A0J;
                        C24750yX.A0F(map2);
                        c32h2 = (C32H) map2.get(num);
                    }
                } while (c32h2 != null);
            }
            linkedListA112.add(c32i);
            linkedListA11.addAll(linkedListA112);
        }
        return AbstractC12100Xa.A0m(linkedListA11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0086, code lost:
    
        if (r0 != null) goto L44;
     */
    @Deprecated(message = "Visitation ID has been mostly deprecated for Attribution ID. If you are adding new\n        use cases of Visitation ID, please contact the Navigation Ranking and Data team to\n        validate.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String A03() {
        String string;
        if (((C02P) this.A07.A00.get()) == C02P.A0D) {
            if (this.A01.isEmpty()) {
                string = this.A03;
            } else {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                C3JV c3jv = (C3JV) this.A01.getFirst();
                if (c3jv != null) {
                    sbA0k.append(StringLocaleUtil.A00("%s:%s:%s:%s", c3jv.A03, c3jv.A01, Integer.valueOf(c3jv.A00), c3jv.A02));
                }
                LinkedList linkedList = this.A01;
                Iterator it = linkedList.subList(1, linkedList.size()).iterator();
                while (it.hasNext()) {
                    C3JV c3jv2 = (C3JV) C18N.A0o(it);
                    sbA0k.insert(0, '|');
                    sbA0k.insert(0, StringLocaleUtil.A00("%s:%s:%s:%s", c3jv2.A03, c3jv2.A01, Integer.valueOf(c3jv2.A00), c3jv2.A02));
                }
                this.A03 = sbA0k.toString();
                string = sbA0k.toString();
            }
            return string;
        }
        return null;
    }

    public final synchronized String A04(int i) {
        if (((C02P) this.A07.A00.get()) != C02P.A0D) {
            return null;
        }
        List listA02 = A02();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int iMin = Math.min(listA02.size(), i);
        for (int i2 = 0; i2 < iMin; i2++) {
            AbstractC55722eL abstractC55722eL = (AbstractC55722eL) listA02.get(i2);
            if (abstractC55722eL == null) {
                break;
            }
            String strA00 = C03T.A00(abstractC55722eL instanceof C32I ? ((C32I) abstractC55722eL).A06 : ((C32H) abstractC55722eL).A0G);
            C24750yX.A0C(strA00);
            String str = abstractC55722eL instanceof C32I ? ((C32I) abstractC55722eL).A0D : ((C32H) abstractC55722eL).A08;
            sbA0k.append(strA00);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append(str);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append(abstractC55722eL instanceof C32I ? ((C32I) abstractC55722eL).A0F : ((C32H) abstractC55722eL).A0A);
            sbA0k.append(";");
        }
        int length = sbA0k.length() - 1;
        if (sbA0k.length() > 0 && sbA0k.charAt(length) == ';') {
            sbA0k.deleteCharAt(length);
        }
        return sbA0k.toString();
    }

    public final synchronized LinkedList A05() {
        LinkedList linkedListA11;
        linkedListA11 = C18N.A11();
        Iterator itA0z = C18N.A0z(this.A09);
        while (itA0z.hasNext()) {
            C32I c32i = (C32I) C18N.A0o(itA0z);
            LinkedList linkedListA112 = C18N.A11();
            C32H c32h = c32i.A05;
            if (c32h == null || !c32i.A0M) {
                linkedListA112.add(StringLocaleUtil.A00("<%s,%s>", c32i.A0D, C03T.A00(c32i.A06)));
            } else {
                while (c32h.A0J.size() == 1) {
                    c32h = ((C32H[]) c32h.A0J.values().toArray(new C32H[0]))[0];
                    linkedListA112.add(StringLocaleUtil.A00("<%s,%s>", c32h.A08, C03T.A00(c32h.A0G)));
                }
                C32H c32h2 = c32i.A05;
                Set set = AbstractC55722eL.A00;
                C24750yX.A0F(c32h2);
                do {
                    Class cls = c32h2.A0G;
                    if (!set.contains(C03T.A00(cls))) {
                        linkedListA112.add(StringLocaleUtil.A00("<%s,%s>", c32h2.A08, C03T.A00(cls)));
                    }
                    Integer num = c32h2.A0H;
                    if (num == null) {
                        break;
                    }
                    Map map = c32i.A0J;
                    C24750yX.A0F(map);
                    c32h2 = (C32H) map.get(num);
                } while (c32h2 != null);
                String str = c32i.A0D;
                if (str != null && !str.equals(XplatRemoteAsset.UNKNOWN)) {
                    linkedListA112.add(StringLocaleUtil.A00("<%s,%s>", c32i.A0D, C03T.A00(c32i.A06)));
                }
            }
            linkedListA11.addAll(linkedListA112);
        }
        return linkedListA11;
    }

    @Deprecated(message = "Visitation ID has been mostly deprecated for Attribution ID. If you are adding new\n        use cases of Visitation ID, please contact the Navigation Ranking and Data team to\n        validate.")
    public final synchronized void A06() {
        if (!this.A09.isEmpty()) {
            List<AbstractC55722eL> listA02 = A02();
            LinkedList linkedListA11 = C18N.A11();
            loop0: while (true) {
                C3JV c3jv = null;
                for (AbstractC55722eL abstractC55722eL : listA02) {
                    if (abstractC55722eL instanceof C32J) {
                        C32J c32j = (C32J) abstractC55722eL;
                        boolean z = c32j instanceof C32I;
                        String strA00 = AbstractC33004Fhf.A00(z ? ((C32I) c32j).A0B : ((C32H) c32j).A07, z ? ((C32I) c32j).A0A : ((C32H) c32j).A06);
                        Class cls = z ? ((C32I) c32j).A06 : ((C32H) c32j).A0G;
                        if (InterfaceC75303cp.class.isAssignableFrom(cls)) {
                            if (c3jv != null) {
                                linkedListA11.addFirst(c3jv);
                                c3jv = null;
                            } else if (strA00 != null) {
                                linkedListA11.addFirst(new C3JV(strA00, z ? ((C32I) c32j).A0G : ((C32H) c32j).A0B, z ? ((C32I) c32j).A01 : ((C32H) c32j).A00, z ? ((C32I) c32j).A0H : ((C32H) c32j).A0C));
                            }
                        }
                        if (InterfaceC75323cr.class.isAssignableFrom(cls)) {
                            if (strA00 != null) {
                                linkedListA11.addFirst(new C3JV(strA00, z ? ((C32I) c32j).A0G : ((C32H) c32j).A0B, z ? ((C32I) c32j).A01 : ((C32H) c32j).A00, z ? ((C32I) c32j).A0H : ((C32H) c32j).A0C));
                            }
                        } else if (strA00 != null) {
                            c3jv = new C3JV(strA00, z ? ((C32I) c32j).A0G : ((C32H) c32j).A0B, z ? ((C32I) c32j).A01 : ((C32H) c32j).A00, z ? ((C32I) c32j).A0H : ((C32H) c32j).A0C);
                        }
                    }
                }
                break loop0;
            }
            this.A01 = linkedListA11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0033, code lost:
    
        r5 = r6.A0J;
        p000X.C24750yX.A0F(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x003c, code lost:
    
        if (p000X.C18P.A1X(r8, r5) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x003e, code lost:
    
        r0 = r8.mParentFragment;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0041, code lost:
    
        if (r0 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0043, code lost:
    
        r2 = (p000X.C32H) p000X.C18P.A0f(r8, r5);
        r1 = r6.A0K;
        p000X.C24750yX.A0F(r1);
        r1.remove(p000X.C18O.A0Y(r8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0055, code lost:
    
        if (r2 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0057, code lost:
    
        p000X.C32I.A01(r2, r6);
        r0 = r6.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x005c, code lost:
    
        if (r0 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0064, code lost:
    
        if (r0.A0F != r8.hashCode()) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0066, code lost:
    
        r6.A05 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0069, code lost:
    
        r3 = (p000X.C32H) p000X.C18P.A0f(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x006f, code lost:
    
        if (r3 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0071, code lost:
    
        r2 = (p000X.C32H) p000X.C18P.A0f(r8, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0077, code lost:
    
        if (r2 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0079, code lost:
    
        r3.A0J.remove(java.lang.Integer.valueOf(r2.A0F));
        p000X.C32I.A01(r2, r6);
        r0 = r6.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0089, code lost:
    
        if (r0 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0091, code lost:
    
        if (r0.A0F != r8.hashCode()) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0093, code lost:
    
        r6.A05 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0095, code lost:
    
        r0 = r6.A05;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0097, code lost:
    
        if (r0 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x009f, code lost:
    
        if (r0.A0F != r8.hashCode()) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x00a1, code lost:
    
        r6.A05 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00a3, code lost:
    
        r5.remove(p000X.C18O.A0Y(r8));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void A07(Fragment fragment) {
        Activity activityA00;
        Context context = fragment.getContext();
        if (context != null && (activityA00 = C0A0.A00(context)) != null) {
            Iterator itA0z = C18N.A0z(this.A09);
            while (true) {
                if (!itA0z.hasNext()) {
                    break;
                }
                C32I c32i = (C32I) C18N.A0o(itA0z);
                if (C24750yX.areEqual(c32i.A06, activityA00.getClass()) && c32i.A00 == activityA00.hashCode()) {
                    break;
                }
            }
        }
    }
}
