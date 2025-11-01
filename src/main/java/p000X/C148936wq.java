package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.edit.event.ExitMessageEditEvent;
import com.facebook.xapp.messaging.composer.edit.event.SetMessageEditEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148936wq implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C146906tL A02;
    public final C148926wp A03;
    public final InterfaceC165107nL A04;
    public final boolean A05;

    public C148936wq(C148916wo c148916wo) {
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = false;
        this.A02 = c146906tL;
        InterfaceC165107nL interfaceC165107nL = c148916wo.A01;
        Object obj = interfaceC165107nL;
        if (interfaceC165107nL != null) {
            this.A04 = interfaceC165107nL;
            C148926wp c148926wp = c148916wo.A00;
            obj = c148926wp;
            if (c148926wp != null) {
                this.A03 = c148926wp;
                boolean z = c148916wo.A02;
                Object objValueOf = Boolean.valueOf(z);
                obj = objValueOf;
                if (objValueOf != null) {
                    this.A05 = z;
                    this.A00 = null;
                    return;
                }
            }
        }
        Preconditions.checkNotNull(obj);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C76F.class, ExitMessageEditEvent.class, SetMessageEditEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "InputConnectionPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        C146906tL c146906tL;
        boolean z;
        if (!(composerEvent instanceof C76F)) {
            if (composerEvent instanceof SetMessageEditEvent) {
                c146906tL = this.A02;
                C24750yX.A0G(c146906tL, 0);
                z = true;
            } else {
                if (!(composerEvent instanceof ExitMessageEditEvent)) {
                    return;
                }
                c146906tL = this.A02;
                z = false;
                C24750yX.A0G(c146906tL, 0);
            }
            C146906tL.A01(c146906tL, z);
            return;
        }
        C76F c76f = (C76F) composerEvent;
        InterfaceC165107nL interfaceC165107nL = this.A04;
        C148926wp c148926wp = this.A03;
        boolean z2 = this.A05;
        C146906tL c146906tL2 = this.A02;
        C24750yX.A0G(c137236bs, 0);
        AbstractC93764aE.A0j(1, c76f, interfaceC165107nL, c148926wp);
        C24750yX.A0G(c146906tL2, 5);
        if (C18O.A1Y(c146906tL2.A00, true)) {
            return;
        }
        InputContentInfoCompat inputContentInfoCompat = c76f.A01;
        if ((c76f.A00 & 1) != 0) {
            try {
                inputContentInfoCompat.requestPermission();
            } catch (Exception e) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Error with requestPermission, commit content uri ");
                C18960nH.A0Q("InputConnectionPlugin", e, AnonymousClass001.A0b(inputContentInfoCompat.getContentUri(), sbA0k));
            }
        }
        Context context = c137236bs.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        AbstractC93754aD.A1K(fbUserSessionA0M, inputContentInfoCompat);
        C137366cA c137366cA = (C137366cA) C273418w.A0D(c148926wp.A00);
        CallerContext callerContextA0C = CallerContext.A0C("InputConnectionPlugin", "android_keyboard");
        Uri contentUri = inputContentInfoCompat.getContentUri();
        C24750yX.A0C(contentUri);
        SettableFuture settableFutureA06 = c137366cA.A06(context, contentUri, fbUserSessionA0M, callerContextA0C, interfaceC165107nL);
        C187318rZ c187318rZ = new C187318rZ((Function1) new C22732Aqe(35, inputContentInfoCompat, c148926wp, AbstractC93734aB.A1C(c137236bs)), 6);
        C1E5 c1e5 = C1E5.A01;
        C1E6.A0E(new AOJ(c137236bs, c76f, z2), C2AA.A02(c187318rZ, settableFutureA06, c1e5), c1e5);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A01) {
            return;
        }
        C146906tL c146906tL = this.A02;
        C24750yX.A0G(c146906tL, 0);
        c146906tL.A00 = false;
        this.A01 = true;
    }
}
