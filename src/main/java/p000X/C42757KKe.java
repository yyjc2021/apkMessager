package p000X;

import com.facebook.primitive.textinput.TextInputView;

/* renamed from: X.KKe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42757KKe implements InterfaceC44488KxV {
    public final C2JG A00;
    public final C36894Hf4 A01;

    public C42757KKe(C2JG c2jg, C36894Hf4 c36894Hf4) {
        C18P.A1I(c36894Hf4, c2jg);
        this.A01 = c36894Hf4;
        this.A00 = c2jg;
    }

    @Override // p000X.InterfaceC44488KxV
    public boolean ADT() {
        C36894Hf4 c36894Hf4 = this.A01;
        C2IO.A02(null);
        TextInputView textInputView = c36894Hf4.A02;
        if (textInputView != null) {
            return textInputView.isEnabled();
        }
        return true;
    }

    @Override // p000X.InterfaceC44488KxV
    public void ASX(AbstractC40097J0l abstractC40097J0l) {
        if (abstractC40097J0l instanceof C39407IoX) {
            this.A01.A02();
        } else {
            if (!(abstractC40097J0l instanceof C39406IoW)) {
                throw C18N.A16();
            }
            this.A00.A03(((C39406IoW) abstractC40097J0l).A00 ? EnumC39844Ivp.A0C : EnumC39844Ivp.A0A);
        }
    }
}
