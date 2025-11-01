package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4sb */
/* loaded from: classes4.dex */
public final class C103434sb {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public Boolean A06;
    public final float A07;
    public final float A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final long A0F;
    public final long A0G;
    public final long A0H;
    public final C0M4 A0J;
    public final boolean A0N;
    public final boolean A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;
    public final Set A0j;
    public final C273418w A0K = C273518x.A00(131140);
    public final C273418w A0i = C273518x.A00(131091);
    public final C273418w A0L = C273518x.A00(131090);
    public final C273418w A0h = C273518x.A00(131089);
    public final AtomicInteger A0M = new AtomicInteger(0);
    public final C0M4 A0I = C273318u.A00(66263);

    public C103434sb() {
        List listA0t;
        String[] strArrA1b;
        boolean zAc4 = false;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        if (contextA00 == null) {
            C24750yX.A0F(contextA00);
        }
        this.A0J = C27791Ba.A00(contextA00, 147526);
        this.A0X = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311702223588980L);
        this.A0e = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311702220443248L);
        this.A0S = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311556204727607L);
        String strBGD = ((MobileConfigUnsafeContext) A01(this)).BGD(36874506155721050L);
        C24750yX.A0C(strBGD);
        this.A0j = new HashSet();
        if (strBGD.equals("*")) {
            strArrA1b = new String[]{"background_play", "canvas", "channel", "full_screen", "gif", "inline", "others", "social_player", "tarot", "tv", "video_home", "watch", "watch_and_browse", "watch_scroll", "watch_scroll_app_background", "gaming_with_injected_story"};
        } else {
            List listA0x = AbstractC93744aC.A0x(strBGD, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
            if (listA0x.isEmpty()) {
                listA0t = C17700kr.A00;
                strArrA1b = C18N.A1b(listA0t, 0);
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                strArrA1b = C18N.A1b(listA0t, 0);
            }
        }
        for (String str : strArrA1b) {
            ((AbstractCollection) this.A0j).add(str);
        }
        this.A0a = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311629224939036L);
        this.A0U = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311629225791005L);
        this.A0O = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311629228609061L);
        this.A0B = (int) ((MobileConfigUnsafeContext) A01(this)).AxI(36593104205382890L);
        this.A0N = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311629226446369L);
        this.A09 = (int) ((MobileConfigUnsafeContext) A01(this)).AxI(36593104205513963L);
        this.A0g = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311388691893286L);
        this.A0F = ((MobileConfigUnsafeContext) A01(this)).AxI(36593104203613417L);
        this.A0A = (int) ((MobileConfigUnsafeContext) A01(this)).AxI(36593104203547880L);
        this.A0P = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311629228084770L);
        this.A0Q = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311629228150307L);
        this.A0R = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311629228215844L);
        ((MobileConfigUnsafeContext) A01(this)).AxI(36592369767809832L);
        this.A0f = ((MobileConfigUnsafeContext) A01(this)).Ac4(36310894798964393L);
        ((MobileConfigUnsafeContext) A01(this)).Ac4(36310894796080801L);
        this.A0H = ((MobileConfigUnsafeContext) A01(this)).AxI(36592369773511470L);
        if (((MobileConfigUnsafeContext) A00(this)).Ac4(72339773389605728L)) {
            this.A00 = false;
            this.A01 = false;
            this.A03 = false;
            this.A05 = false;
            this.A04 = false;
        } else {
            this.A00 = ((MobileConfigUnsafeContext) A01(this)).Ac4(36313682199780913L);
            this.A01 = ((MobileConfigUnsafeContext) A01(this)).Ac4(36313682199846450L);
            this.A03 = ((MobileConfigUnsafeContext) A01(this)).Ac4(36313682199911987L);
            this.A05 = ((MobileConfigUnsafeContext) A01(this)).Ac4(36313682200108596L);
            this.A04 = ((MobileConfigUnsafeContext) A01(this)).Ac4(36313682200239669L);
            zAc4 = ((MobileConfigUnsafeContext) A01(this)).Ac4(36313682200305206L);
        }
        this.A02 = zAc4;
        ((MobileConfigUnsafeContext) A01(this)).Ac4(36311392987253799L);
        ((MobileConfigUnsafeContext) A01(this)).Ac4(36311392987319336L);
        this.A0V = ((MobileConfigUnsafeContext) A01(this)).Ac4(36310791709263273L);
        this.A0c = ((MobileConfigUnsafeContext) A01(this)).Ac4(36312995020740854L);
        this.A0G = ((MobileConfigUnsafeContext) A01(this)).AxI(36602888120506820L);
        this.A0T = ((MobileConfigUnsafeContext) A01(this)).Ac4(36321413142365765L);
        this.A0C = 60000;
        this.A08 = 1.0f;
        this.A07 = 1.0f;
        this.A0D = 2;
        this.A0b = true;
        this.A0Y = true;
        this.A0Z = true;
        this.A0d = ((MobileConfigUnsafeContext) A01(this)).Ac4(36312995023689987L);
        this.A0E = (int) ((MobileConfigUnsafeContext) A01(this)).AxI(36593031205160100L);
        this.A0W = ((MobileConfigUnsafeContext) A01(this)).Ac4(36311556228648355L);
    }

    public static final C4A5 A00(C103434sb c103434sb) {
        return (C4A5) c103434sb.A0h.A00.get();
    }

    @NeverInline
    public static final InterfaceC90164Io A01(C103434sb c103434sb) {
        return (InterfaceC90164Io) c103434sb.A0i.A00.get();
    }

    public static final boolean A02(C103434sb c103434sb) {
        C0M4 c0m4 = c103434sb.A0K.A00;
        c0m4.get();
        Boolean boolA0b = c103434sb.A06;
        if (boolA0b == null) {
            if (((C02S) c0m4.get()).A02 == C02P.A0Q) {
                return false;
            }
            boolA0b = C18P.A0b(A01(c103434sb), 36311620615474646L);
            c103434sb.A06 = boolA0b;
            if (boolA0b == null) {
                return false;
            }
        }
        return boolA0b.booleanValue();
    }
}
