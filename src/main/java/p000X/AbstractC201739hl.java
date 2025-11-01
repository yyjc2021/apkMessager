package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectAttribution;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectManifest;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.privacy.e2ee.EncryptedBlob;
import java.util.Iterator;

/* renamed from: X.9hl */
/* loaded from: classes5.dex */
public abstract class AbstractC201739hl {
    public void A00() {
        if (this instanceof C174538Cx) {
            Iterator it = C174528Cw.A00(((C174538Cx) this).A00).A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC1919993c) it.next()).A01();
            }
        }
    }

    public void A01(EffectAttribution effectAttribution, EffectManifest effectManifest, EffectServiceHost effectServiceHost, String str) {
        if (this instanceof C174538Cx) {
            C24750yX.A0G(str, 0);
            C8HU c8huA00 = C174528Cw.A00(((C174538Cx) this).A00);
            if (effectAttribution != null) {
                c8huA00.A0Q.put(str, effectAttribution);
            }
        }
    }

    public void A02(EffectManifest effectManifest) {
    }

    public void A03(String str) throws NumberFormatException {
        C209219x1 c209219x1;
        EffectItem effectItem;
        AbstractC21063A0r abstractC21063A0r;
        Integer num;
        int iIntValue;
        if (this instanceof C174538Cx) {
            C24750yX.A0G(str, 0);
            C174528Cw c174528Cw = ((C174538Cx) this).A00;
            C8HU c8huA00 = C174528Cw.A00(c174528Cw);
            EffectItem effectItemA04 = c8huA00.A00;
            if (!str.equals(effectItemA04 != null ? ((BaseItem) effectItemA04).A09 : null)) {
                effectItemA04 = c8huA00.A04(str);
            }
            c8huA00.A04 = effectItemA04;
            Iterator it = c8huA00.A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC1919993c) it.next()).A03(c8huA00.A04);
            }
            C1918191y c1918191y = (C1918191y) C273418w.A0D(c174528Cw.A0I);
            FbUserSession fbUserSession = c174528Cw.A0A;
            long j = Long.parseLong(str);
            C24750yX.A0G(fbUserSession, 0);
            if (!((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A0N) {
                C1918191y.A01(c1918191y, j, (short) 2);
            }
            C209219x1 c209219x12 = c174528Cw.A03;
            if (C24750yX.areEqual(c209219x12 != null ? ((BaseItem) c209219x12.A0C).A09 : null, str)) {
                c209219x1 = c174528Cw.A03;
            } else {
                C209219x1 c209219x13 = c174528Cw.A04;
                if (!C24750yX.areEqual(c209219x13 != null ? ((BaseItem) c209219x13.A0C).A09 : null, str)) {
                    C209219x1 c209219x14 = c174528Cw.A05;
                    if (C24750yX.areEqual(c209219x14 != null ? ((BaseItem) c209219x14.A0C).A09 : null, str)) {
                        c209219x1 = c174528Cw.A05;
                    }
                    effectItem = C174528Cw.A00(c174528Cw).A04;
                    if (effectItem != null || !effectItem.A04() || effectItem.A0x || (num = (abstractC21063A0r = (AbstractC21063A0r) C272118f.A01(67449)).A01) == null || (iIntValue = num.intValue()) >= 101) {
                        return;
                    }
                    abstractC21063A0r.A03 = true;
                    AbstractC21063A0r.A00(abstractC21063A0r, iIntValue, ((101 - iIntValue) * EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) / 5);
                    return;
                }
                c209219x1 = c174528Cw.A04;
            }
            if (c209219x1 != null) {
                c209219x1.A03 = C273418w.A01(c209219x1.A0A);
                C209659yG c209659yG = (C209659yG) C273418w.A0D(c174528Cw.A0F);
                C209659yG.A00(fbUserSession, c209219x1, c209659yG, Boolean.valueOf(C174528Cw.A01(c174528Cw).A0F()), C0RG.A00, c209659yG.A01());
                C207309sf c207309sf = c209659yG.A01;
                synchronized (c207309sf) {
                    int i = c207309sf.A00;
                    if (i == 0) {
                        c207309sf.A01 = SystemClock.elapsedRealtime();
                    }
                    c207309sf.A00 = i + 1;
                }
            }
            effectItem = C174528Cw.A00(c174528Cw).A04;
            if (effectItem != null) {
            }
        }
    }

    public void A04(String str) {
        Number number;
        if (this instanceof C174538Cx) {
            C174528Cw c174528Cw = ((C174538Cx) this).A00;
            C8HU c8huA00 = C174528Cw.A00(c174528Cw);
            c8huA00.A04 = null;
            Iterator it = c8huA00.A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC1919993c) it.next()).A03(c8huA00.A04);
            }
            C1918191y c1918191y = (C1918191y) C273418w.A0D(c174528Cw.A0I);
            FbUserSession fbUserSession = c174528Cw.A0A;
            long j = str != null ? Long.parseLong(str) : 0L;
            C24750yX.A0G(fbUserSession, 0);
            if (((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A0N || (number = (Number) c1918191y.A00.get(j)) == null) {
                return;
            }
            C273418w.A0C(c1918191y.A01).markerEnd(51970053, number.intValue(), (short) 2);
        }
    }

    public void A05(String str, Throwable th) throws NumberFormatException {
        if (this instanceof C174538Cx) {
            C24750yX.A0G(str, 0);
            C174528Cw c174528Cw = ((C174538Cx) this).A00;
            Iterator it = C174528Cw.A00(c174528Cw).A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC1919993c) it.next()).A04(str, th);
            }
            C1918191y c1918191y = (C1918191y) C273418w.A0D(c174528Cw.A0I);
            FbUserSession fbUserSession = c174528Cw.A0A;
            long j = Long.parseLong(str);
            C24750yX.A0G(fbUserSession, 0);
            if (AbstractC165637oT.A1a(fbUserSession)) {
                return;
            }
            C1918191y.A01(c1918191y, j, (short) 3);
        }
    }
}
