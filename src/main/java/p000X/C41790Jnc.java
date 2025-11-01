package p000X;

import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.Jnc */
/* loaded from: classes8.dex */
public final class C41790Jnc {
    public static final K5Y A05 = new K5Y();
    public C273418w A00;
    public C273418w A01;
    public Set A02;
    public ConcurrentHashMap A03;
    public volatile Integer A04;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return C18M.A00(56);
            case 1:
                return AbstractC165597oP.A00(539);
            case 2:
                return "e2ee";
            case 3:
                return "network_error";
            case 4:
                return "first_load";
            case 5:
                return "surface";
            case 6:
                return "revision_id";
            case 7:
                return "avatar_session_id";
            case 8:
                return AbstractC165597oP.A00(574);
            case 9:
                return "style_id";
            default:
                return AnonymousClass000.A00(205);
        }
    }

    public final void A01(AbstractC40115J1e abstractC40115J1e) {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i;
        short s;
        Integer num = this.A04;
        if (num != null) {
            int iIntValue = num.intValue();
            A04(C0RG.A01, abstractC40115J1e.A00);
            if (abstractC40115J1e.equals(C37880HzW.A00) || abstractC40115J1e.equals(C37884Hza.A00) || abstractC40115J1e.equals(C37881HzX.A00)) {
                quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
                i = 744830963;
                s = 3;
            } else {
                if (!abstractC40115J1e.equals(C37883HzZ.A00) && !abstractC40115J1e.equals(C37882HzY.A00)) {
                    throw C18N.A16();
                }
                quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
                i = 744830963;
                s = 2;
            }
            quickPerformanceLoggerA0C.markerEnd(i, iIntValue, s);
            this.A03.clear();
            this.A04 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0019, code lost:
    
        r4 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(AbstractC40116J1f abstractC40116J1f) {
        Object objPutIfAbsent;
        Integer num = this.A04;
        if (num != null) {
            int iIntValue = num.intValue();
            ConcurrentHashMap concurrentHashMap = this.A03;
            Class<?> cls = abstractC40116J1f.getClass();
            C08O c08oA1G = AbstractC93734aB.A1G(cls);
            Object obj = concurrentHashMap.get(c08oA1G);
            if (obj == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(c08oA1G, obj)) != null) {
                obj = objPutIfAbsent;
            }
            Number number = (Number) obj;
            QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(abstractC40116J1f.A00);
            sbA0k.append('_');
            quickPerformanceLoggerA0C.markerPoint(744830963, iIntValue, AnonymousClass001.A0b(number, sbA0k));
            AnonymousClass001.A1E(AbstractC93734aB.A1G(cls), concurrentHashMap, number.intValue() + 1);
        }
    }

    public final synchronized void A03(Integer num, Integer num2, String str, boolean z) {
        String strA0r;
        Integer num3;
        boolean zA0Q = C24750yX.A0Q(0, num, num2);
        if (this.A04 == null) {
            int iNextInt = new Random().nextInt();
            C273418w.A0C(this.A01).markerStart(744830963, iNextInt, zA0Q);
            this.A04 = Integer.valueOf(iNextInt);
            int iIntValue = num2.intValue();
            String strA00 = iIntValue != 0 ? iIntValue != zA0Q ? iIntValue != 2 ? AbstractC22351AkC.A00(21) : "suggested_tab_open" : "stax_avatar_sticker_tray" : "stax_suggested_tab";
            A04(C0RG.A00, num.intValue() != 0 ? "retry_button_pressed" : "keyboard_shown");
            A04(C0RG.A0C, Boolean.valueOf(z));
            A04(C0RG.A0j, strA00);
            Integer num4 = C0RG.A0Y;
            Set set = this.A02;
            A04(num4, AbstractC22353AkE.A0q(set.contains(strA00)));
            Integer num5 = C0RG.A0u;
            C141366jS c141366jS = ((AvatarConfigRepository) C273418w.A0D(this.A00)).A00;
            Integer numValueOf = null;
            if (c141366jS == null || (strA0r = AbstractC165617oR.A0r(c141366jS.A02)) == null) {
                strA0r = "";
            }
            A04(num5, strA0r);
            A04(C0RG.A15, str);
            if (!z) {
                Integer num6 = C0RG.A02;
                C141366jS c141366jS2 = ((AvatarConfigRepository) C273418w.A0D(this.A00)).A00;
                A04(num6, c141366jS2 != null ? Long.valueOf(c141366jS2.A01) : null);
            }
            Integer num7 = C0RG.A1O;
            C141366jS c141366jS3 = ((AvatarConfigRepository) C273418w.A0D(this.A00)).A00;
            if (c141366jS3 != null && (num3 = c141366jS3.A03) != null) {
                int iIntValue2 = num3.intValue();
                int i = 1;
                if (iIntValue2 != 0) {
                    i = 2;
                    if (iIntValue2 != zA0Q) {
                        numValueOf = null;
                    }
                }
                numValueOf = Integer.valueOf(i);
            }
            A04(num7, numValueOf);
            set.add(strA00);
        }
    }

    public final void A04(Integer num, Object obj) {
        C24750yX.A0G(num, 0);
        Integer num2 = this.A04;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            if (obj instanceof String) {
                C273418w.A0C(this.A01).markerAnnotate(744830963, iIntValue, A00(num), (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                C273418w.A0C(this.A01).markerAnnotate(744830963, iIntValue, A00(num), AnonymousClass001.A1U(obj));
            } else if (obj instanceof Integer) {
                C273418w.A0C(this.A01).markerAnnotate(744830963, iIntValue, A00(num), AnonymousClass001.A01(obj));
            } else if (obj instanceof Long) {
                C273418w.A0C(this.A01).markerAnnotate(744830963, iIntValue, A00(num), AnonymousClass001.A07(obj));
            }
        }
    }
}
