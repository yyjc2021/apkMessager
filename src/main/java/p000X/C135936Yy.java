package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.List;

/* renamed from: X.6Yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135936Yy implements InterfaceC164827mp {
    public InterfaceC30123E9j A00;
    public Capabilities A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C135946Yz A07;
    public final C6Z0 A08;
    public final Context A09;
    public final FbUserSession A0A;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C135926Yx A0D;

    public C135936Yy(Context context, FbUserSession fbUserSession, C135926Yx c135926Yx) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A0A = fbUserSession;
        this.A09 = context;
        this.A05 = C273518x.A00(16759);
        this.A03 = C273518x.A00(68315);
        this.A01 = AbstractC84663wf.A02;
        this.A02 = C273318u.A00(67775);
        this.A04 = C273318u.A00(68380);
        this.A06 = C273318u.A00(68383);
        this.A0D = c135926Yx;
        this.A07 = new C135946Yz(context);
        this.A08 = new C6Z0(0.5f, 0.5f, context.getResources().getDimensionPixelSize(2132344944) * 0.5f, Float.MAX_VALUE);
        this.A0B = C27791Ba.A00(context, 68367);
        this.A0C = C27791Ba.A00(context, 66930);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164827mp
    public boolean ADm(View view, float f, int i) {
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(this.A0D.A00, i);
        if ((interfaceC22329AjqA01 instanceof C181488gO) && this.A01.A00(42)) {
            FbUserSession fbUserSession = this.A0A;
            C8Z1 c8z1 = (C8Z1) AbstractC29061Hl.A04(this.A09, fbUserSession, 68163);
            C181488gO c181488gO = (C181488gO) interfaceC22329AjqA01;
            Message message = c181488gO.A03;
            C24750yX.A0B(message);
            if (c8z1.A04(message) && !((C182088hX) this.A0B.get()).A01(fbUserSession, c181488gO, null)) {
                ThreadSummary threadSummary = c181488gO.A05;
                if (threadSummary != null && ThreadKey.A0q(threadSummary.A0i)) {
                    C273418w.A0G(this.A02);
                    C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
                    C4GG c4ggA0e = C18N.A0e(threadSummary.A1B);
                    while (c4ggA0e.hasNext()) {
                        ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
                        C24750yX.A0F(threadParticipantA0j);
                        User userA00 = c48332Ba.A00(C18N.A0a(C2NN.A02(threadParticipantA0j)));
                        if (userA00 != null && userA00.A02() != C2MA.NOT_BLOCKED) {
                            break;
                        }
                    }
                    if (!((C141176j1) C273418w.A0D(this.A04)).A03(threadSummary)) {
                        ImmutableSet immutableSet = C2A7.A07;
                        interfaceC22304AjR = message.A09;
                        if (interfaceC22304AjR == null) {
                        }
                        ImmutableList immutableList = message.A10;
                        return immutableList != null ? true : true;
                    }
                } else if (!((C141176j1) C273418w.A0D(this.A04)).A03(threadSummary) && !((C1079054s) C273418w.A0D(this.A06)).A00(threadSummary) && !((C182098hY) this.A0C.get()).A00(fbUserSession, c181488gO, null)) {
                    ImmutableSet immutableSet2 = C2A7.A07;
                    interfaceC22304AjR = message.A09;
                    if (interfaceC22304AjR == null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (immutableListBGY = c118265hNBG0.BGY()) != null && immutableListBGY.contains(C6GL.A0M)) {
                        return false;
                    }
                    ImmutableList immutableList2 = message.A10;
                    return immutableList2 != null ? true : true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC164827mp
    public int BHP() {
        return (int) (this.A08.A00 / 0.5f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        return p000X.C0RG.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if (r2 != false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        return p000X.C0RG.A01;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (r2 != false) goto L10;
     */
    @Override // p000X.InterfaceC164827mp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer BHw(View view, int i) {
        InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(this.A0D.A00, i);
        boolean zA00 = AbstractC49292Ff.A00(this.A09);
        if (interfaceC22329AjqA01 instanceof C181488gO) {
            C273418w.A0G(this.A05);
            if (C2A7.A0B(this.A0A, ((C181488gO) interfaceC22329AjqA01).A03)) {
            }
        }
    }

    @Override // p000X.InterfaceC164827mp
    public float BIK() {
        return 0.5f;
    }

    @Override // p000X.InterfaceC164827mp
    public List BOD(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        return C24750yX.A07(c44c.A0I);
    }

    @Override // p000X.InterfaceC164827mp
    public void C23(Canvas canvas, C44C c44c, Integer num, float f) {
        C24750yX.A0H(canvas, 0, c44c);
        C24750yX.A0G(num, 4);
        View view = (View) C24750yX.A07(c44c.A0I).get(0);
        float bottom = view.getBottom() + view.getTop();
        C135946Yz c135946Yz = this.A07;
        c135946Yz.A01(num, f, bottom, canvas.getWidth());
        c135946Yz.draw(canvas);
    }

    @Override // p000X.InterfaceC164827mp
    public void CZ0(View view, int i) {
        if (this.A00 != null) {
            InterfaceC22329Ajq interfaceC22329AjqA01 = C134476Sv.A01(this.A0D.A00, i);
            if (interfaceC22329AjqA01 instanceof C181488gO) {
                InterfaceC30123E9j interfaceC30123E9j = this.A00;
                C24750yX.A0F(interfaceC30123E9j);
                interfaceC30123E9j.CPN((C181488gO) interfaceC22329AjqA01);
            }
        }
    }
}
