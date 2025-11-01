package p000X;

import androidx.compose.runtime.MutableState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S6G extends AbstractC58722TbZ implements InterfaceC50573Oao {
    public EnumC56735STs A00;
    public InterfaceC60060U5u A01;
    public Function0 A02;
    public Function1 A03;
    public boolean A04;
    public boolean A05;
    public C57251Sjg A06;
    public Function1 A07;

    public static final void A00(S6G s6g) {
        C59819TyB c59819TyBA00 = C59819TyB.A00(s6g, 16);
        C59819TyB c59819TyBA002 = C59819TyB.A00(s6g, 17);
        boolean z = s6g.A04;
        C57251Sjg c57251Sjg = new C57251Sjg();
        c57251Sjg.A01 = c59819TyBA00;
        c57251Sjg.A00 = c59819TyBA002;
        c57251Sjg.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        s6g.A06 = c57251Sjg;
        s6g.A07 = s6g.A05 ? C59831TyN.A00(s6g, 19) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0062  */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.Sex, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    @Override // p000X.InterfaceC50573Oao
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
        TS6 ts6;
        Function1 function1;
        boolean z;
        ?? r1;
        interfaceC60094U7o.Cvk(T9h.A0K, true);
        interfaceC60094U7o.Cvk(T9h.A0C, this.A03);
        boolean zA1W = C18O.A1W(this.A00, EnumC56735STs.A03);
        C57251Sjg c57251Sjg = this.A06;
        if (!zA1W) {
            if (c57251Sjg != null) {
                ts6 = T9h.A0B;
                interfaceC60094U7o.Cvk(ts6, c57251Sjg);
                function1 = this.A07;
                if (function1 != null) {
                }
                AbstractC58722TbZ.A06(AbstractC58316T9g.A07, interfaceC60094U7o, U3P.A00(C59819TyB.A00(this, 18), 41));
                TZR tzr = (TZR) this.A01;
                z = tzr.A01;
                int i = MutableState.A00(tzr.A00).A05;
                if (z) {
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC60094U7o.Cvk(T9h.A00, r1);
                return;
            }
            C24750yX.A0O("scrollAxisRange");
            throw C0RU.createAndThrow();
        }
        if (c57251Sjg != null) {
            ts6 = T9h.A0c;
            interfaceC60094U7o.Cvk(ts6, c57251Sjg);
            function1 = this.A07;
            if (function1 != null) {
                AbstractC58722TbZ.A06(AbstractC58316T9g.A0L, interfaceC60094U7o, function1);
            }
            AbstractC58722TbZ.A06(AbstractC58316T9g.A07, interfaceC60094U7o, U3P.A00(C59819TyB.A00(this, 18), 41));
            TZR tzr2 = (TZR) this.A01;
            z = tzr2.A01;
            int i2 = MutableState.A00(tzr2.A00).A05;
            if (z) {
                Object obj = new Object();
                r1.A01 = 1;
                r1.A00 = i2;
                r1 = obj;
            } else {
                C57128Sex c57128Sex = new C57128Sex();
                r1.A01 = i2;
                r1.A00 = 1;
                r1 = c57128Sex;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC60094U7o.Cvk(T9h.A00, r1);
            return;
        }
        C24750yX.A0O("scrollAxisRange");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDv() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BYF() {
        return true;
    }
}
