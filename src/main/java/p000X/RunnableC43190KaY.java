package p000X;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.KaY */
/* loaded from: classes8.dex */
public final class RunnableC43190KaY implements Runnable {
    public static final String __redex_internal_original_name = "DebugOverlayViewPlugin$updateData$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C39229Ijy A01;

    public RunnableC43190KaY(FbUserSession fbUserSession, C39229Ijy c39229Ijy) {
        this.A01 = c39229Ijy;
        this.A00 = fbUserSession;
    }

    public static void A00(String str, AbstractCollection abstractCollection, Object[] objArr) {
        abstractCollection.add(new SpannableString(StringFormatUtil.formatStrLocaleSafe(str, objArr)));
    }

    /* JADX WARN: Removed duplicated region for block: B:222:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0122 A[PHI: r6
      0x0122: PHI (r6v10 X.5by) = (r6v4 X.5by), (r6v11 X.5by) binds: [B:278:0x0120, B:276:0x011c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0126 A[PHI: r6
      0x0126: PHI (r6v9 X.5by) = (r6v4 X.5by), (r6v10 X.5by) binds: [B:278:0x0120, B:280:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x012a A[PHI: r5 r6
      0x012a: PHI (r5v6 X.5by) = (r5v10 X.5by), (r5v11 X.5by) binds: [B:282:0x0128, B:280:0x0124] A[DONT_GENERATE, DONT_INLINE]
      0x012a: PHI (r6v5 X.5by) = (r6v9 X.5by), (r6v10 X.5by) binds: [B:282:0x0128, B:280:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x012e A[PHI: r5 r6
      0x012e: PHI (r5v9 X.5by) = (r5v6 X.5by), (r5v10 X.5by) binds: [B:284:0x012c, B:282:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x012e: PHI (r6v8 X.5by) = (r6v5 X.5by), (r6v9 X.5by) binds: [B:284:0x012c, B:282:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x017c A[LOOP:0: B:290:0x0176->B:292:0x017c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x019a A[PHI: r3 r5 r6
      0x019a: PHI (r3v20 java.lang.String) = (r3v19 java.lang.String), (r3v24 java.lang.String) binds: [B:284:0x012c, B:286:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r5v7 X.5by) = (r5v6 X.5by), (r5v9 X.5by) binds: [B:284:0x012c, B:286:0x0130] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r6v6 X.5by) = (r6v5 X.5by), (r6v8 X.5by) binds: [B:284:0x012c, B:286:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x02e7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SpannableString spannableStringA0d;
        C167227rv c167227rv;
        C167327sI c167327sIA04;
        boolean zContains;
        C167227rv c167227rv2;
        C167327sI c167327sIA042;
        C132196Jx c132196Jx;
        Iterator itA12;
        FbTextView fbTextView;
        int i;
        Iterator it;
        C39229Ijy c39229Ijy = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map map = c39229Ijy.A0E;
        Object obj = map.get("Streaming");
        if (obj == null || !obj.equals("RTC")) {
            Set set = c39229Ijy.A0G;
            for (Object obj2 : set) {
                String strA0c = AnonymousClass001.A0c(obj2, map);
                if (strA0c != null && strA0c.length() != 0) {
                    A00("%s=%s", arrayListA0t, new Object[]{obj2, strA0c});
                }
            }
            Iterator itA122 = AnonymousClass001.A12(map);
            while (itA122.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA122);
                Object key = entryA13.getKey();
                String strA0i = AnonymousClass001.A0i(entryA13);
                if (!set.contains(key) && (!C24750yX.areEqual(key, "Stream Type") || strA0i == null || !strA0i.equals("stream"))) {
                    if (!C24750yX.areEqual(key, "Version") || strA0i == null || !strA0i.equals("old_api_exo ")) {
                        if (C24750yX.areEqual(key, "Color")) {
                            if (strA0i != null && strA0i.length() != 0) {
                                try {
                                    c39229Ijy.A05.setTextColor(Color.parseColor(strA0i));
                                } catch (IllegalArgumentException unused) {
                                }
                            }
                        } else if (C24750yX.areEqual(key, "Format")) {
                            if (strA0i != null) {
                                spannableStringA0d = AbstractC36435HSq.A0d(AbstractC10760Rg.A0N(strA0i, ' '));
                                int iA08 = AbstractC18130li.A08(spannableStringA0d, "[[", 0, false);
                                int iA082 = AbstractC18130li.A08(spannableStringA0d, "]]", 0, false);
                                if (iA08 >= 0 && iA082 > 0) {
                                    spannableStringA0d.setSpan(new ForegroundColorSpan(-256), iA08, iA082 + 2, 33);
                                }
                                int iA083 = AbstractC18130li.A08(spannableStringA0d, "- ", 0, false);
                                int iA084 = AbstractC18130li.A08(spannableStringA0d, "kbps", 0, false);
                                if (iA083 >= 0 && iA084 > 0) {
                                    spannableStringA0d.setSpan(new ForegroundColorSpan(-16711681), iA083 + 1, iA084, 33);
                                }
                                arrayListA0t.add(spannableStringA0d);
                            }
                        } else if (strA0i != null && strA0i.length() != 0) {
                            spannableStringA0d = AbstractC36435HSq.A0d(StringFormatUtil.formatStrLocaleSafe(" %s=%s", key, strA0i));
                            arrayListA0t.add(spannableStringA0d);
                        }
                    }
                }
            }
        }
        if (c39229Ijy.A0N) {
            TreeSet treeSet = c39229Ijy.A0H;
            if (treeSet.isEmpty() || treeSet.contains("BufferInfo")) {
                Object obj3 = c39229Ijy.A0I.get();
                if (c39229Ijy.A0J.get() != null && obj3 != null && (c167227rv = c39229Ijy.A07) != null && (c167327sIA04 = c167227rv.A04()) != null) {
                    int iA0z = c167327sIA04.A0z();
                    AtomicReference atomicReference = c167327sIA04.A1z;
                    InterfaceC22337Ajy interfaceC22337Ajy = (InterfaceC22337Ajy) atomicReference.get();
                    int iBN5 = interfaceC22337Ajy == null ? 0 : interfaceC22337Ajy.BN5();
                    int i2 = 0 < iBN5 ? iBN5 : 0;
                    float fA0x = c167327sIA04.A0x();
                    InterfaceC22337Ajy interfaceC22337Ajy2 = (InterfaceC22337Ajy) atomicReference.get();
                    int iAZv = (interfaceC22337Ajy2 == null ? 0 : interfaceC22337Ajy2.AZv()) - iA0z;
                    int i3 = 0 < iAZv ? iAZv : 0;
                    int iA12 = c167327sIA04.A12() - iA0z;
                    int i4 = 0 < iA12 ? iA12 : 0;
                    InterfaceC22337Ajy interfaceC22337Ajy3 = (InterfaceC22337Ajy) atomicReference.get();
                    int iBKO = interfaceC22337Ajy3 == null ? 0 : interfaceC22337Ajy3.BKO();
                    int i5 = (0 < iBKO ? iBKO : 0) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    InterfaceC22337Ajy interfaceC22337Ajy4 = (InterfaceC22337Ajy) atomicReference.get();
                    A00("%s=%sms, %s=%skb, %s=%sms, %s=%sms, %s=%sms %s=%sx", arrayListA0t, new Object[]{"Buf", Integer.valueOf(i2), "Buf", Integer.valueOf(i5), "Aud", Integer.valueOf(i3), "Vid", Integer.valueOf(i4), "Lat", Integer.valueOf((interfaceC22337Ajy4 == null ? 0 : interfaceC22337Ajy4.AwT()) - iA0z), "Speed", Float.valueOf(fA0x)});
                    A00("E2E Latency=%sms, Client clock offset=%sms", arrayListA0t, new Object[]{c167327sIA04.A15(), c167327sIA04.A0M});
                }
            }
        } else if (!c39229Ijy.A0M && !c39229Ijy.A0K) {
        }
        if (c39229Ijy.A0N) {
            TreeSet treeSet2 = c39229Ijy.A0H;
            if (!treeSet2.isEmpty()) {
                zContains = treeSet2.contains("LatencyInfo");
            }
            Object obj4 = c39229Ijy.A0I.get();
            if (c39229Ijy.A0J.get() != null && obj4 != null && (c167227rv2 = c39229Ijy.A07) != null && (c167327sIA042 = c167227rv2.A04()) != null) {
                c167327sIA042.A0z();
                InterfaceC22337Ajy interfaceC22337Ajy5 = (InterfaceC22337Ajy) c167327sIA042.A1z.get();
                int iBN52 = interfaceC22337Ajy5 != null ? 0 : interfaceC22337Ajy5.BN5();
                int i6 = 0 < iBN52 ? iBN52 : 0;
                float fA0x2 = c167327sIA042.A0x();
                c132196Jx = (C132196Jx) c167327sIA042.A0W.get();
                if (c132196Jx != null || (enumC115515by = c132196Jx.targetLatencyLevel) == null) {
                    EnumC115515by enumC115515by = EnumC115515by.A06;
                    if (c132196Jx == null) {
                        EnumC115515by enumC115515by2 = c132196Jx.currentLatencyLevel;
                        if (enumC115515by2 == null) {
                            enumC115515by2 = EnumC115515by.A06;
                            if (c132196Jx != null) {
                                String str = c132196Jx.decisionReasons;
                                if (str == null) {
                                    str = "Undefined";
                                    int i7 = c132196Jx == null ? -1 : c132196Jx.targetBuffer;
                                    A00("%s=%sms, %s=%sms, %s=%sx\n%s=%s %s=%s %s=%s", arrayListA0t, new Object[]{"Buf", Integer.valueOf(i6), "targetBuf", Integer.valueOf(i7), "Speed", Float.valueOf(fA0x2), "target", enumC115515by.toString(), "current", enumC115515by2.toString(), "reason", str});
                                    A00("E2E Latency=%sms", arrayListA0t, new Object[]{c167327sIA042.A15()});
                                }
                            }
                        }
                    }
                }
            }
            Map map2 = c39229Ijy.A0F;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            itA12 = AnonymousClass001.A12(map2);
            while (itA12.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA12);
                spannableStringBuilder.append((CharSequence) AbstractC36435HSq.A0d(StringFormatUtil.formatStrLocaleSafe("%s=%s ", entryA132.getKey(), entryA132.getValue())));
            }
            arrayListA0t.add(AbstractC36435HSq.A0d(spannableStringBuilder.toString()));
            fbTextView = c39229Ijy.A05;
            if (arrayListA0t.isEmpty()) {
                i = c39229Ijy.A03.getVisibility() == 0 ? 8 : 0;
            }
            fbTextView.setVisibility(i);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            it = arrayListA0t.iterator();
            while (it.hasNext()) {
                spannableStringBuilder2.append((CharSequence) it.next());
                if (c39229Ijy.A0K) {
                    spannableStringBuilder2.append((CharSequence) "\n");
                }
            }
            fbTextView.setText(spannableStringBuilder2);
            if (fbTextView.getVisibility() == 0 || !c39229Ijy.A0L || arrayListA0t.size() < 3) {
                return;
            }
            String strA0k = AbstractC10760Rg.A0k((String) c39229Ijy.A0J.get(), " - ", spannableStringBuilder2.toString());
            C24750yX.A0C(strA0k);
            if (strA0k.equals(c39229Ijy.A0D)) {
                return;
            }
            C18960nH.A0F("video-overlay", strA0k);
            c39229Ijy.A0D = strA0k;
            return;
        }
        zContains = c39229Ijy.A0K;
        if (zContains) {
            Object obj42 = c39229Ijy.A0I.get();
            if (c39229Ijy.A0J.get() != null) {
                c167327sIA042.A0z();
                InterfaceC22337Ajy interfaceC22337Ajy52 = (InterfaceC22337Ajy) c167327sIA042.A1z.get();
                if (interfaceC22337Ajy52 != null) {
                }
                if (0 < iBN52) {
                }
                float fA0x22 = c167327sIA042.A0x();
                c132196Jx = (C132196Jx) c167327sIA042.A0W.get();
                if (c132196Jx != null) {
                    EnumC115515by enumC115515by3 = EnumC115515by.A06;
                    if (c132196Jx == null) {
                    }
                }
            }
        }
        Map map22 = c39229Ijy.A0F;
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
        itA12 = AnonymousClass001.A12(map22);
        while (itA12.hasNext()) {
        }
        arrayListA0t.add(AbstractC36435HSq.A0d(spannableStringBuilder3.toString()));
        fbTextView = c39229Ijy.A05;
        if (arrayListA0t.isEmpty()) {
        }
        fbTextView.setVisibility(i);
        SpannableStringBuilder spannableStringBuilder22 = new SpannableStringBuilder();
        it = arrayListA0t.iterator();
        while (it.hasNext()) {
        }
        fbTextView.setText(spannableStringBuilder22);
        if (fbTextView.getVisibility() == 0) {
        }
    }
}
