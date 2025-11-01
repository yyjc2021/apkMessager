package p000X;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.net.Uri;
import android.util.SparseIntArray;
import androidx.media.AudioAttributesCompat;
import androidx.media.AudioAttributesImplApi26;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.3sC */
/* loaded from: classes3.dex */
public final class C82503sC {
    public C125335vC A00;
    public C54003QlR A01;
    public boolean A02;
    public boolean A03;
    public final AudioManager.OnAudioFocusChangeListener A04;
    public final C82513sD A05;
    public final InterfaceC55676Rmd A06;
    public final Deque A07;
    public final C0WC A08;
    public final C0WF A09;
    public final C82523sE A0A;

    public C82503sC() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A05 = (C82513sD) AbstractC272018e.A07(contextA00, 65726);
        this.A0A = (C82523sE) C272118f.A01(148437);
        this.A07 = new LinkedList();
        this.A06 = new InterfaceC55676Rmd() { // from class: X.3sF
            @Override // p000X.InterfaceC55676Rmd
            public final void CKa(Integer num) {
                C24750yX.A0G(num, 0);
                C1BN.A09();
                int iIntValue = num.intValue();
                if (iIntValue == 3 || iIntValue == 2 || iIntValue == 1) {
                    C82503sC c82503sC = this.A00;
                    C54003QlR c54003QlR = c82503sC.A01;
                    if (c54003QlR != null) {
                        c54003QlR.A0C(c82503sC.A06);
                    }
                    c82503sC.A01 = null;
                    C82503sC.A00(c82503sC);
                }
            }
        };
        this.A04 = new AudioManager.OnAudioFocusChangeListener() { // from class: X.3sG
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                C82503sC c82503sC;
                C54003QlR c54003QlR;
                if (i == -3 || i == -2) {
                    C82503sC c82503sC2 = this.A00;
                    C54003QlR c54003QlR2 = c82503sC2.A01;
                    if (c54003QlR2 == null || c54003QlR2.A0E()) {
                        return;
                    }
                    c82503sC2.A02 = true;
                    C54003QlR c54003QlR3 = c82503sC2.A01;
                    C24750yX.A0F(c54003QlR3);
                    c54003QlR3.A07();
                    return;
                }
                if (i == -1) {
                    C54003QlR c54003QlR4 = this.A00.A01;
                    if (c54003QlR4 != null) {
                        c54003QlR4.A0A();
                        return;
                    }
                    return;
                }
                if (i == 1 && (c54003QlR = (c82503sC = this.A00).A01) != null && c54003QlR.A0E() && c82503sC.A02) {
                    c82503sC.A02 = false;
                    C54003QlR c54003QlR5 = c82503sC.A01;
                    C24750yX.A0F(c54003QlR5);
                    c54003QlR5.A09();
                }
            }
        };
        C0VW c0vwA00 = AbstractC07270Ab.A00(null);
        this.A08 = c0vwA00;
        this.A09 = c0vwA00;
    }

    public static final void A00(C82503sC c82503sC) {
        c82503sC.A02 = false;
        C54003QlR c54003QlR = c82503sC.A01;
        if (c54003QlR != null) {
            c54003QlR.A0A();
            return;
        }
        Deque deque = c82503sC.A07;
        if (deque.isEmpty()) {
            C82513sD c82513sD = c82503sC.A05;
            C125335vC c125335vC = c82503sC.A00;
            if (c125335vC == null) {
                C24750yX.A0O("focusRequest");
                throw C0RU.createAndThrow();
            }
            c82513sD.A00(c125335vC);
            c82503sC.A08.D60(null);
            return;
        }
        SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
        C5v9 c5v9 = new C5v9();
        AudioAttributes.Builder builder = c5v9.A00;
        builder.setLegacyStreamType(0);
        builder.setUsage(2);
        builder.setContentType(1);
        AudioAttributesImplApi26 audioAttributesImplApi26A00 = c5v9.A00();
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.A00 = audioAttributesImplApi26A00;
        C125345vD c125345vD = new C125345vD(2);
        c125345vD.A03 = audioAttributesCompat;
        c125345vD.A01(c82503sC.A04);
        C125335vC c125335vCA00 = c125345vD.A00();
        c82503sC.A00 = c125335vCA00;
        c82503sC.A05.A01(c125335vCA00);
        C54003QlR c54003QlR2 = (C54003QlR) deque.remove();
        c82503sC.A01 = c54003QlR2;
        C24750yX.A0F(c54003QlR2);
        c54003QlR2.A0B(c82503sC.A06);
        C54003QlR c54003QlR3 = c82503sC.A01;
        C24750yX.A0F(c54003QlR3);
        c54003QlR3.A08();
        c82503sC.A03 = true;
    }

    @NeverInline
    public final C54003QlR A01() {
        Deque deque = this.A07;
        return deque.isEmpty() ? this.A01 : (C54003QlR) deque.peekLast();
    }

    public final C54003QlR A02(Uri uri) {
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C54003QlR c54003QlR = (C54003QlR) AbstractC272018e.A05(148436);
        C24750yX.A0G(fbUserSessionA03, 3);
        c54003QlR.A01 = uri;
        c54003QlR.A04 = null;
        C273418w.A0G(c54003QlR.A0A);
        c54003QlR.A06 = C18N.A1X(C1CO.A03(), 72341109125093912L);
        this.A07.add(c54003QlR);
        return c54003QlR;
    }

    public final C54003QlR A03(Uri uri) {
        Object next;
        C54003QlR c54003QlR = this.A01;
        if (c54003QlR != null && AbstractC54002ao.A01(c54003QlR.A05(), uri)) {
            return this.A01;
        }
        Iterator it = this.A07.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (AbstractC54002ao.A01(((C54003QlR) next).A05(), uri)) {
                break;
            }
        }
        return (C54003QlR) next;
    }

    public final C54003QlR A04(Uri uri, C6BT c6bt) {
        C24750yX.A0G(uri, 0);
        FbUserSession fbUserSessionA03 = C1BN.A03();
        C54003QlR c54003QlR = (C54003QlR) AbstractC272018e.A05(148436);
        C24750yX.A0G(fbUserSessionA03, 3);
        c54003QlR.A01 = uri;
        c54003QlR.A04 = c6bt;
        C273418w.A0G(c54003QlR.A0A);
        c54003QlR.A06 = C18N.A1X(C1CO.A03(), 72341109125093912L);
        Deque deque = this.A07;
        deque.clear();
        this.A08.D60(null);
        deque.add(c54003QlR);
        A00(this);
        return c54003QlR;
    }

    public final void A05() {
        C54003QlR c54003QlR = this.A01;
        if (c54003QlR != null) {
            this.A02 = false;
            c54003QlR.A07();
        }
    }

    public final void A06() {
        C54003QlR c54003QlR = this.A01;
        if (c54003QlR != null) {
            c54003QlR.A0C(this.A06);
            C54003QlR c54003QlR2 = this.A01;
            if (c54003QlR2 != null) {
                c54003QlR2.A0A();
            }
            this.A01 = null;
        }
        Deque deque = this.A07;
        Iterator it = deque.iterator();
        C24750yX.A0C(it);
        while (it.hasNext()) {
            C54003QlR c54003QlR3 = (C54003QlR) it.next();
            c54003QlR3.A06();
            c54003QlR3.A0A();
        }
        deque.clear();
        this.A08.D60(null);
        if (this.A03) {
            this.A03 = false;
        }
    }

    @NeverInline
    public final boolean A07() {
        C54003QlR c54003QlR = this.A01;
        return (c54003QlR == null || c54003QlR.A0E()) ? false : true;
    }
}
