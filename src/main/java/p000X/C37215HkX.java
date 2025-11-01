package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.HkX */
/* loaded from: classes8.dex */
public final class C37215HkX extends GestureDetector.SimpleOnGestureListener {
    public final FbUserSession A00;
    public final /* synthetic */ AbstractC39147IhN A01;

    public C37215HkX(FbUserSession fbUserSession, AbstractC39147IhN abstractC39147IhN) {
        C24750yX.A0G(fbUserSession, 2);
        this.A01 = abstractC39147IhN;
        this.A00 = fbUserSession;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        String strBNI;
        C24750yX.A0G(motionEvent, 0);
        AbstractC39147IhN abstractC39147IhN = this.A01;
        C0M4 c0m4 = abstractC39147IhN.A08.A00;
        if (((JWZ) c0m4.get()).A00() && !abstractC39147IhN.A03) {
            C6IC c6icA01 = AbstractC39147IhN.A01(abstractC39147IhN);
            C6J9 c6j9 = ((AbstractC36482HUz) abstractC39147IhN).A05;
            if (c6j9 != null) {
                strBNI = c6j9.A03();
            } else {
                L6R l6r = ((AbstractC36482HUz) abstractC39147IhN).A07;
                strBNI = l6r != null ? l6r.BNI() : null;
            }
            if (c6icA01 == null || strBNI == null || !((JWZ) c0m4.get()).A00()) {
                return true;
            }
            C24750yX.A0G(C0RG.A00, 1);
            C39124Igw c39124Igw = new C39124Igw();
            c39124Igw.A00 = motionEvent;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6icA01.A0A(c39124Igw);
            return true;
        }
        return super.onDoubleTap(motionEvent);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        AbstractC39147IhN.A01(this.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0096  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        AbstractC39147IhN abstractC39147IhN = this.A01;
        EnumC39801Iv8 enumC39801Iv8 = abstractC39147IhN.A00;
        EnumC39801Iv8 enumC39801Iv82 = EnumC39801Iv8.A05;
        if (enumC39801Iv8 == enumC39801Iv82 || enumC39801Iv8 == EnumC39801Iv8.A04) {
            L6Q l6q = ((AbstractC36482HUz) abstractC39147IhN).A08;
            if (AbstractC39147IhN.A00(abstractC39147IhN) != C6IX.A07) {
                if (abstractC39147IhN.A04) {
                    AbstractC39147IhN.A02(abstractC39147IhN, 500L);
                } else if (l6q == null ? AbstractC39147IhN.A00(abstractC39147IhN) != C6IX.A08 : !l6q.isPlaying()) {
                    abstractC39147IhN.A0k();
                } else {
                    EnumC39801Iv8 enumC39801Iv83 = abstractC39147IhN.A00;
                    if (enumC39801Iv83 != EnumC39801Iv8.A04) {
                        if (enumC39801Iv83 != enumC39801Iv82) {
                            throw AnonymousClass001.A0P("State should be AUTO or ALWAYS_VISIBLE_UNTIL_CLICKED");
                        }
                        abstractC39147IhN.A0j();
                        AbstractC39147IhN.A03(abstractC39147IhN, 500L);
                    }
                }
            }
        }
        FbUserSession fbUserSession = this.A00;
        C40691qE c40691qE = (C40691qE) C272118f.A01(16691);
        String strA00 = C18M.A00(51);
        if (!c40691qE.A06(strA00) || !C18N.A1X(C1CO.A08(), 36310632786625547L)) {
            return true;
        }
        Context contextA0B = AbstractC93734aB.A0B(abstractC39147IhN);
        C24750yX.A0G(fbUserSession, 0);
        if (!((C40691qE) C272118f.A01(16691)).A06(strA00)) {
            return true;
        }
        ((C42024Ju1) C272118f.A01(115155)).A08(contextA0B, new K9H(), null, null, strA00);
        return true;
    }
}
