package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* renamed from: X.7rv */
/* loaded from: classes5.dex */
public final class C167227rv implements InterfaceC165437nx {
    public C167227rv A00;
    public C167227rv A01;
    public InterfaceC164627mV A02;
    public WeakReference A03;
    public WeakReference A04;
    public WeakReference A05;
    public final AnonymousClass061 A06;
    public final C167317sH A07;
    public final C7sD A08;
    public final C82N A09;
    public final HashMap A0A;
    public final Map A0B;
    public final Map A0C;
    public final Map A0D;
    public volatile C6I4 A0E;
    public volatile C6I3 A0F;
    public volatile C6I3 A0G;
    public volatile PlayerOrigin A0H;
    public volatile VideoPlayerParams A0I;
    public volatile C167207rt A0J;
    public volatile AbstractC188128tk A0K;
    public volatile C6J9 A0L;
    public volatile Boolean A0M;
    public volatile Boolean A0N;
    public volatile Boolean A0O;
    public volatile Double A0P;
    public volatile Float A0Q;
    public volatile Integer A0R;
    public volatile Integer A0S;
    public volatile Integer A0T;
    public volatile Integer A0U;
    public volatile WeakReference A0V;
    public volatile WeakReference A0W;
    public volatile WeakReference A0X;
    public volatile WeakReference A0Y;
    public volatile WeakReference A0Z;
    public volatile boolean A0a;
    public volatile boolean A0b;
    public volatile boolean A0c;
    public volatile boolean A0d;
    public volatile boolean A0e;
    public volatile boolean A0f;
    public volatile boolean A0g;
    public volatile boolean A0h;
    public volatile boolean A0i;
    public C167327sI currentFbGrootPlayerStrongReference;

    public C167227rv(C82N c82n) {
        this.A09 = c82n;
        this.A0D = new ConcurrentHashMap();
        this.A0C = new ConcurrentHashMap();
        this.A06 = new AnonymousClass061();
        this.A0B = Collections.synchronizedMap(new HashMap());
        this.A03 = new WeakReference(null);
        this.A04 = new WeakReference(null);
        this.A0A = new HashMap();
        this.A0H = PlayerOrigin.A0m;
        this.A05 = new WeakReference(null);
        this.A08 = new C7sD();
        this.A0E = C6I4.A05;
        this.A0g = true;
        this.A0U = C0RG.A00;
        this.A0P = Double.valueOf(-1.0d);
        this.A07 = new C167317sH();
    }

    public static void A00(C167327sI c167327sI, C167227rv c167227rv) {
        C89A c89a;
        WeakReference weakReference = c167227rv.A0W;
        if (weakReference == null || (c89a = (C89A) weakReference.get()) == null) {
            return;
        }
        c89a.A00 = c167327sI;
    }

    public static final void A01(C167227rv c167227rv) {
        C167327sI c167327sIA04 = c167227rv.A04();
        if (c167327sIA04 != null) {
            C167327sI.A0K(c167327sIA04.A04, c167327sIA04, true);
            ViewGroup viewGroupA03 = c167227rv.A03();
            WeakReference weakReference = c167227rv.A0V;
            if (weakReference != null) {
                weakReference.get();
            }
            if (viewGroupA03 == null) {
                C18960nH.A0F("VideoState", "Groot video container is null. Not detaching.");
            }
            A00(null, c167227rv);
            c167327sIA04.A1L(null);
        }
    }

    @NeverInline
    public final int A02() {
        C167327sI c167327sIA04 = A04();
        if (c167327sIA04 != null) {
            return c167327sIA04.Ahp();
        }
        return 0;
    }

    public final ViewGroup A03() {
        WeakReference weakReference = this.A0X;
        if (weakReference != null) {
            return (ViewGroup) weakReference.get();
        }
        return null;
    }

    public final C167327sI A04() {
        return (C167327sI) this.A03.get();
    }

    public final C89L A05() {
        WeakReference weakReference = this.A0Y;
        if (weakReference != null) {
            return (C89L) weakReference.get();
        }
        return null;
    }

    @NeverInline
    public final C6IX A06() {
        C167327sI c167327sI = (C167327sI) this.A03.get();
        if (c167327sI != null) {
            return c167327sI.B6L();
        }
        return null;
    }

    @NeverInline
    public final C6IC A07() {
        WeakReference weakReference = this.A0Z;
        if (weakReference != null) {
            return (C6IC) weakReference.get();
        }
        return null;
    }

    public final ImmutableMap A08() {
        Map map = this.A0B;
        String strA00 = AbstractC36434HSp.A00(33);
        if (!map.containsKey(strA00)) {
            J2T j2t = new J2T();
            j2t.A00 = "UNSET";
            map.put(strA00, j2t);
        }
        return AbstractC165607oQ.A0y(map);
    }

    public final void A09() {
        C167327sI c167327sI = (C167327sI) this.A03.get();
        if (c167327sI != null) {
            c167327sI.hashCode();
            c167327sI.A1G(EnumC105054wK.A2p);
            C89L c89l = c167327sI.A08;
            if (c89l != null) {
                c89l.A03(this.A08);
            }
        }
        this.A03 = AbstractC93734aB.A1C(null);
        this.currentFbGrootPlayerStrongReference = null;
        this.A04 = AbstractC93734aB.A1C(null);
        this.A0Z = null;
        this.A0Y = null;
        this.A0V = null;
        this.A0J = null;
        this.A0X = null;
        this.A0R = null;
        this.A0S = null;
        this.A0F = null;
        this.A0D.clear();
        this.A0B.clear();
        this.A0G = null;
        this.A0h = false;
        this.A0c = false;
        this.A0K = null;
        this.A07.A00.set(null);
    }

    public final void A0A(C167327sI c167327sI) {
        C89L c89l;
        C167327sI c167327sI2 = (C167327sI) this.A03.get();
        if (c167327sI2 != null && c167327sI2 != c167327sI) {
            if (c167327sI2.isPlaying()) {
                C18960nH.A0O("VideoState", "There's a different FbGrootPlayer[%s] still playing!", AbstractC165617oR.A0v(c167327sI2));
                c167327sI2.Cgd(EnumC105054wK.A24);
            }
            C89L c89l2 = c167327sI2.A08;
            if (c89l2 != null) {
                c89l2.A03(this.A08);
            }
        }
        if (c167327sI2 != c167327sI) {
            this.A03 = new WeakReference(c167327sI);
            if (c167327sI == null || (c89l = c167327sI.A08) == null) {
                return;
            }
            c89l.A02(this.A08);
        }
    }

    public final void A0B(String str, String str2) {
        HashMap map = this.A0A;
        synchronized (map) {
            if (!map.containsKey(str)) {
                map.put(str, str2);
            }
        }
    }

    @Override // p000X.InterfaceC165437nx
    public InterfaceC164627mV BNF() {
        InterfaceC164627mV interfaceC164627mV = this.A02;
        return interfaceC164627mV == null ? new AHA() : interfaceC164627mV;
    }

    @Override // p000X.InterfaceC165437nx
    public String BNI() {
        String strBNI;
        C167327sI c167327sIA04 = A04();
        if (c167327sIA04 != null && (strBNI = c167327sIA04.BNI()) != null) {
            return strBNI;
        }
        C6J9 c6j9 = this.A0L;
        if (c6j9 != null) {
            return c6j9.A03();
        }
        return null;
    }

    @Override // p000X.InterfaceC165437nx
    public View BNl() {
        C167327sI c167327sIA04 = A04();
        if (c167327sIA04 != null) {
            return c167327sIA04.BNl();
        }
        return null;
    }

    @Override // p000X.InterfaceC162907ja
    public void Cqg(C6G2 c6g2) throws JSONException {
        C24750yX.A0G(c6g2, 0);
        c6g2.A02(C0RG.A15, AbstractC50862Ofx.A00(56));
        c6g2.A02(C0RG.A00, this.A0H.toString());
        c6g2.A02(C0RG.A1J, null);
        Object obj = A08().get(AbstractC36434HSp.A00(33));
        if (obj == null) {
            obj = "UNSET";
        }
        c6g2.A02(C0RG.A1L, obj.toString());
        C6J9 c6j9 = this.A0L;
        if (c6j9 != null) {
            c6j9.Cqg(c6g2);
        }
        C167327sI c167327sIA04 = A04();
        if (c167327sIA04 != null) {
            c167327sIA04.Cqg(c6g2);
        }
    }

    public C167227rv() {
        this(null);
    }
}
