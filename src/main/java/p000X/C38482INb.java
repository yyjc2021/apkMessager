package p000X;

import com.meta.metaai.imagine.model.ImageAspectRatio;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.INb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38482INb extends C1H4 {
    public C29X A00;
    public AnonymousClass473 A01;
    public C39508IqB A02;
    public ImageAspectRatio A03;
    public Function1 A04;
    public Function1 A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        InterfaceC44182KsQ interfaceC44182KsQ = this.A02.A00;
        if (interfaceC44182KsQ instanceof C42854KNz) {
            return new IOX(this.A00, C43750KkY.A00(this, 28));
        }
        List list = (List) C2J4.A00(c479229a, C43764Kkm.A00(c479229a, interfaceC44182KsQ, this, 3), new Object[]{interfaceC44182KsQ, Boolean.valueOf(this.A07)});
        AnonymousClass473 anonymousClass473 = this.A01;
        ImageAspectRatio imageAspectRatio = this.A03;
        Integer num = C0RG.A01;
        C29X c29x = this.A00;
        C43992Kon c43992KonA01 = C43992Kon.A01(this, 23);
        C43992Kon c43992KonA012 = C43992Kon.A01(this, 24);
        HT6 ht6 = new HT6(this, 40);
        C36628Had c36628HadA00 = C36628Had.A00(this, 26);
        C43750KkY c43750KkYA00 = C43750KkY.A00(this, 29);
        C43750KkY c43750KkYA002 = C43750KkY.A00(this, 30);
        C43992Kon c43992KonA013 = C43992Kon.A01(this, 25);
        C43992Kon c43992KonA014 = C43992Kon.A01(this, 26);
        C43992Kon c43992KonA015 = C43992Kon.A01(this, 21);
        C43992Kon c43992KonA016 = C43992Kon.A01(this, 22);
        C43750KkY c43750KkYA003 = C43750KkY.A00(this, 27);
        C43578Khj c43578Khj = C43578Khj.A00;
        C24750yX.A0G(anonymousClass473, 1);
        C24750yX.A0G(list, 2);
        AbstractC93744aC.A1L(imageAspectRatio, 3, num);
        C24750yX.A0G(c43578Khj, 17);
        C24750yX.A0G(c29x, 24);
        IRA ira = new IRA();
        ira.A01 = anonymousClass473;
        ira.A04 = list;
        ira.A02 = imageAspectRatio;
        ira.A0B = c43992KonA01;
        ira.A0C = c43992KonA012;
        ira.A0G = ht6;
        ira.A0F = c36628HadA00;
        ira.A03 = num;
        ira.A0I = true;
        ira.A0H = true;
        ira.A06 = c43750KkYA00;
        ira.A07 = c43750KkYA002;
        ira.A08 = c43578Khj;
        ira.A0J = true;
        ira.A09 = c43992KonA013;
        ira.A0D = c43992KonA014;
        ira.A0A = c43992KonA015;
        ira.A0E = c43992KonA016;
        ira.A00 = c29x;
        ira.A05 = c43750KkYA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ira;
    }
}
