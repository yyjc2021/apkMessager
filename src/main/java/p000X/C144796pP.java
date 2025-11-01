package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux;
import com.facebook.xapp.messaging.composer.messagereply.event.SetMessageReplySummaryEvent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144796pP implements InterfaceC164827mp {
    public final Context A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C4H5 A04;

    public C144796pP(Context context, C4H5 c4h5) {
        C24750yX.A0G(c4h5, 2);
        this.A00 = context;
        this.A04 = c4h5;
        Integer num = C0RG.A0C;
        this.A03 = AnonymousClass016.A00(num, new C186648qN(this, 26));
        this.A01 = AnonymousClass016.A00(num, C144806pQ.A00);
        this.A02 = AnonymousClass016.A00(num, new C186648qN(this, 25));
    }

    private final View A00(View view) {
        if (C186278pj.A00(1, view.getTag())) {
            return view;
        }
        if (view instanceof ViewGroup) {
            C10280Oz c10280Oz = new C10280Oz((ViewGroup) view);
            while (c10280Oz.hasNext()) {
                View viewA00 = A00((View) c10280Oz.next());
                if (viewA00 != null) {
                    return viewA00;
                }
            }
        }
        return null;
    }

    private final InterfaceC21908AcS A01(View view) {
        View viewA00 = A00(view);
        if (viewA00 == null) {
            return null;
        }
        Object tag = viewA00.getTag();
        C24750yX.A0K(tag, "null cannot be cast to non-null type com.facebook.messaging.msys.thread.reply.swipe.ReplySwipeTouchHelperDecorator.ReplySwipeTag");
        return (InterfaceC21908AcS) ((C186278pj) tag).A00;
    }

    @Override // p000X.InterfaceC164827mp
    public boolean ADm(View view, float f, int i) {
        View viewA00;
        C24750yX.A0G(view, 0);
        InterfaceC21908AcS interfaceC21908AcSA01 = A01(view);
        if (interfaceC21908AcSA01 != null) {
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcSA01;
            InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
            Capabilities capabilities = c131016Ek.A01.A00;
            if (!C6E4.A01(interfaceC164647mX) && capabilities.A00(42) && !capabilities.A00(21) && ((C159427dc) this.A01.getValue()).BWl(interfaceC164647mX) && (viewA00 = A00(view)) != null) {
                int[] iArr = new int[2];
                viewA00.getLocationOnScreen(iArr);
                int i2 = iArr[1];
                int height = viewA00.getHeight() + i2;
                if (f >= i2 && f <= height) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC164827mp
    public int BHP() {
        return (int) (((C6Z0) this.A03.getValue()).A00 / BIK());
    }

    @Override // p000X.InterfaceC164827mp
    public Integer BHw(View view, int i) {
        InterfaceC164647mX interfaceC164647mX;
        C24750yX.A0G(view, 0);
        boolean zA00 = AbstractC49292Ff.A00(this.A00);
        InterfaceC21908AcS interfaceC21908AcSA01 = A01(view);
        return (interfaceC21908AcSA01 == null || (interfaceC164647mX = ((C131016Ek) interfaceC21908AcSA01).A00) == null || !((AbstractC187088rA) interfaceC164647mX).A0F ? !zA00 : zA00) ? C0RG.A01 : C0RG.A00;
    }

    @Override // p000X.InterfaceC164827mp
    public float BIK() {
        return ((C6Z0) this.A03.getValue()).A03;
    }

    @Override // p000X.InterfaceC164827mp
    public List BOD(C44C c44c) {
        C24750yX.A0G(c44c, 0);
        View view = c44c.A0I;
        C24750yX.A0B(view);
        return AbstractC16250gj.A1F(A00(view));
    }

    @Override // p000X.InterfaceC164827mp
    public void C23(Canvas canvas, C44C c44c, Integer num, float f) {
        AbstractC93754aD.A1K(canvas, c44c);
        C24750yX.A0G(num, 4);
        View view = c44c.A0I;
        C24750yX.A0B(view);
        View viewA00 = A00(view);
        if (viewA00 != null) {
            float top = view.getTop() + viewA00.getBottom() + view.getTop() + viewA00.getTop();
            C0K4 c0k4 = this.A02;
            ((C135946Yz) c0k4.getValue()).A01(num, f, top, canvas.getWidth());
            ((View) c0k4.getValue()).draw(canvas);
        }
    }

    @Override // p000X.InterfaceC164827mp
    public void CZ0(View view, int i) {
        InterfaceC164647mX interfaceC164647mX;
        C24750yX.A0G(view, 0);
        InterfaceC21908AcS interfaceC21908AcSA01 = A01(view);
        if (interfaceC21908AcSA01 == null || (interfaceC164647mX = ((C131016Ek) interfaceC21908AcSA01).A00) == null) {
            return;
        }
        C4H5 c4h5 = this.A04;
        SetMessageReplySummaryEvent setMessageReplySummaryEvent = new SetMessageReplySummaryEvent();
        setMessageReplySummaryEvent.A00 = interfaceC164647mX;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4h5.ARf(setMessageReplySummaryEvent);
        if (C6EI.A09(interfaceC164647mX)) {
            c4h5.ARf(new AddAiBotCommandsWithNux(null, C24750yX.A07(new C22571Anq(EnumC134246Ry.A03))));
        }
    }
}
