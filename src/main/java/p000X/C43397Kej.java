package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kej, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43397Kej extends C0RQ implements Function0 {
    public final /* synthetic */ Context $androidContext;
    public final /* synthetic */ InterfaceC44494Kxb $content;
    public final /* synthetic */ boolean $isBottomSection;
    public final /* synthetic */ Function0 $onOpenItemCTAClick;
    public final /* synthetic */ int $sectionIndex;
    public final /* synthetic */ boolean $showDateInContainerIfExists;
    public final /* synthetic */ boolean $useTextStreamingCallback;
    public final /* synthetic */ C41691Jls this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43397Kej(Context context, C41691Jls c41691Jls, InterfaceC44494Kxb interfaceC44494Kxb, Function0 function0, int i, boolean z, boolean z2, boolean z3) {
        super(0);
        this.$content = interfaceC44494Kxb;
        this.this$0 = c41691Jls;
        this.$useTextStreamingCallback = z;
        this.$sectionIndex = i;
        this.$isBottomSection = z2;
        this.$onOpenItemCTAClick = function0;
        this.$androidContext = context;
        this.$showDateInContainerIfExists = z3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Object obj;
        Integer num;
        C41691Jls c41691Jls;
        C42860KOi c42860KOi;
        int i;
        Integer numValueOf;
        IKN ikn;
        InterfaceC44494Kxb interfaceC44494Kxb = this.$content;
        if (interfaceC44494Kxb instanceof C42860KOi) {
            c41691Jls = this.this$0;
            c42860KOi = (C42860KOi) interfaceC44494Kxb;
            i = this.$sectionIndex;
            numValueOf = null;
        } else {
            if (!(interfaceC44494Kxb instanceof C42855KOd)) {
                obj = null;
                obj = null;
                obj = null;
                obj = null;
                obj = null;
                obj = null;
                obj = null;
                obj = null;
                if (interfaceC44494Kxb instanceof KOX) {
                    List list = ((KOX) interfaceC44494Kxb).A00;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : list) {
                        if (obj2 instanceof C42864KOm) {
                            arrayListA0t.add(obj2);
                        }
                    }
                    C41691Jls c41691Jls2 = this.this$0;
                    C41780JnQ c41780JnQ = c41691Jls2.A05;
                    if (!c41780JnQ.A08) {
                        InterfaceC44493Kxa interfaceC44493Kxa = c41691Jls2.A02;
                        if (interfaceC44493Kxa != null) {
                            return interfaceC44493Kxa.Aqc(arrayListA0t);
                        }
                        return obj;
                    }
                    AnonymousClass473 anonymousClass473 = c41691Jls2.A00;
                    AbstractC189058vW abstractC189058vW = c41691Jls2.A04;
                    InterfaceC44640Kzz interfaceC44640Kzz = c41691Jls2.A03;
                    boolean z = c41780JnQ.A05;
                    int i2 = this.$sectionIndex;
                    C24750yX.A0G(anonymousClass473, 2);
                    IQ1 iq1 = new IQ1();
                    iq1.A05 = arrayListA0t;
                    iq1.A01 = anonymousClass473;
                    iq1.A04 = c41780JnQ;
                    iq1.A03 = abstractC189058vW;
                    iq1.A02 = interfaceC44640Kzz;
                    iq1.A06 = z;
                    iq1.A00 = i2;
                    ikn = iq1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return ikn;
                }
                if (interfaceC44494Kxb instanceof KOa) {
                    Integer num2 = IRO.A07;
                    AnonymousClass473 anonymousClass4732 = this.this$0.A00;
                    KOa kOa = (KOa) interfaceC44494Kxb;
                    List<C40935JYp> list2 = kOa.A01;
                    Iterator it = list2.iterator();
                    String strA0Z = "";
                    while (it.hasNext()) {
                        strA0Z = AbstractC10760Rg.A0Z(strA0Z, ((C40935JYp) it.next()).A00);
                    }
                    String str = kOa.A00;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list2);
                    for (C40935JYp c40935JYp : list2) {
                        String str2 = c40935JYp.A00;
                        String str3 = c40935JYp.A01;
                        switch (str3.hashCode()) {
                            case -2024225567:
                                if (str3.equals("METHOD")) {
                                    num = C0RG.A0Y;
                                }
                                C24750yX.A0G(num, 2);
                                C40939JYt c40939JYt = new C40939JYt();
                                c40939JYt.A01 = str2;
                                c40939JYt.A00 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(c40939JYt);
                                break;
                            case -1981034679:
                                if (str3.equals("NUMBER")) {
                                    num = C0RG.A0j;
                                }
                                C24750yX.A0G(num, 2);
                                C40939JYt c40939JYt2 = new C40939JYt();
                                c40939JYt2.A01 = str2;
                                c40939JYt2.A00 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(c40939JYt2);
                                break;
                            case -96425527:
                                if (str3.equals("KEYWORD")) {
                                    num = C0RG.A01;
                                }
                                C24750yX.A0G(num, 2);
                                C40939JYt c40939JYt22 = new C40939JYt();
                                c40939JYt22.A01 = str2;
                                c40939JYt22.A00 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(c40939JYt22);
                                break;
                            case 82449:
                                if (str3.equals("STR")) {
                                    num = C0RG.A0C;
                                }
                                C24750yX.A0G(num, 2);
                                C40939JYt c40939JYt222 = new C40939JYt();
                                c40939JYt222.A01 = str2;
                                c40939JYt222.A00 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(c40939JYt222);
                                break;
                            case 282073252:
                                if (str3.equals("OPERATOR")) {
                                    num = C0RG.A0u;
                                }
                                C24750yX.A0G(num, 2);
                                C40939JYt c40939JYt2222 = new C40939JYt();
                                c40939JYt2222.A01 = str2;
                                c40939JYt2222.A00 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(c40939JYt2222);
                                break;
                            case 1668381247:
                                if (str3.equals("COMMENT")) {
                                    num = C0RG.A0N;
                                }
                                C24750yX.A0G(num, 2);
                                C40939JYt c40939JYt22222 = new C40939JYt();
                                c40939JYt22222.A01 = str2;
                                c40939JYt22222.A00 = num;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA1R.add(c40939JYt22222);
                                break;
                        }
                        num = C0RG.A00;
                        C24750yX.A0G(num, 2);
                        C40939JYt c40939JYt222222 = new C40939JYt();
                        c40939JYt222222.A01 = str2;
                        c40939JYt222222.A00 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA1R.add(c40939JYt222222);
                    }
                    C24750yX.A0H(strA0Z, 1, str);
                    KOQ koq = new KOQ();
                    koq.A00 = strA0Z;
                    koq.A01 = str;
                    koq.A02 = arrayListA1R;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C41691Jls c41691Jls3 = this.this$0;
                    C41780JnQ c41780JnQ2 = c41691Jls3.A05;
                    AbstractC189058vW abstractC189058vW2 = c41691Jls3.A04;
                    boolean z2 = c41780JnQ2.A05;
                    boolean z3 = c41780JnQ2.A0A;
                    C24750yX.A0G(anonymousClass4732, 1);
                    IRO iro = new IRO();
                    iro.A00 = anonymousClass4732;
                    iro.A02 = koq;
                    iro.A03 = c41780JnQ2;
                    iro.A01 = abstractC189058vW2;
                    iro.A05 = z2;
                    iro.A04 = z3;
                    ikn = iro;
                } else if (interfaceC44494Kxb instanceof KOZ) {
                    Integer num3 = C38577IQt.A07;
                    AnonymousClass473 anonymousClass4733 = this.this$0.A00;
                    LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                    List list3 = ((KOZ) interfaceC44494Kxb).A00;
                    int i3 = 0;
                    for (Object obj3 : list3) {
                        int i4 = i3 + 1;
                        if (i3 >= 0) {
                            C40936JYq c40936JYq = (C40936JYq) obj3;
                            int i5 = 0;
                            for (Object obj4 : c40936JYq.A00) {
                                int i6 = i5 + 1;
                                if (i5 >= 0) {
                                    String str4 = (String) obj4;
                                    boolean z4 = c40936JYq.A01;
                                    C24750yX.A0G(str4, 1);
                                    JAJ jaj = new JAJ();
                                    jaj.A02 = str4;
                                    jaj.A01 = i3;
                                    jaj.A00 = i5;
                                    jaj.A03 = z4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    linkedHashSetA1B.add(jaj);
                                    i5 = i6;
                                }
                            }
                            i3 = i4;
                        }
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    List listA0m = AbstractC12100Xa.A0m(linkedHashSetA1B);
                    int size = list3.size();
                    C40936JYq c40936JYq2 = (C40936JYq) AbstractC12100Xa.A0a(list3, 0);
                    int size2 = c40936JYq2 != null ? c40936JYq2.A00.size() : 0;
                    KOR kor = new KOR();
                    kor.A02 = listA0m;
                    kor.A01 = size;
                    kor.A00 = size2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C41691Jls c41691Jls4 = this.this$0;
                    C41780JnQ c41780JnQ3 = c41691Jls4.A05;
                    AbstractC189058vW abstractC189058vW3 = c41691Jls4.A04;
                    boolean z5 = c41780JnQ3.A0A;
                    C24750yX.A0G(anonymousClass4733, 1);
                    C38577IQt c38577IQt = new C38577IQt();
                    c38577IQt.A00 = anonymousClass4733;
                    c38577IQt.A02 = kor;
                    c38577IQt.A03 = c41780JnQ3;
                    c38577IQt.A01 = abstractC189058vW3;
                    c38577IQt.A04 = z5;
                    ikn = c38577IQt;
                } else if (interfaceC44494Kxb instanceof KOV) {
                    J94 j94 = ((KOV) interfaceC44494Kxb).A00;
                    C41691Jls c41691Jls5 = this.this$0;
                    C41780JnQ c41780JnQ4 = c41691Jls5.A05;
                    AbstractC189058vW abstractC189058vW4 = c41691Jls5.A04;
                    boolean z6 = c41780JnQ4.A0A;
                    C24750yX.A0G(j94, 1);
                    C38573IQp c38573IQp = new C38573IQp();
                    c38573IQp.A01 = j94;
                    c38573IQp.A02 = c41780JnQ4;
                    c38573IQp.A00 = abstractC189058vW4;
                    c38573IQp.A03 = z6;
                    ikn = c38573IQp;
                } else if (interfaceC44494Kxb instanceof C42861KOj) {
                    List list4 = ((C42861KOj) interfaceC44494Kxb).A00;
                    C41691Jls c41691Jls6 = this.this$0;
                    Function0 function0 = this.$onOpenItemCTAClick;
                    C43986Kod c43986KodA00 = C43986Kod.A00(c41691Jls6, 47);
                    C24750yX.A0G(c41691Jls6, 2);
                    IMU imu = new IMU();
                    imu.A01 = list4;
                    imu.A00 = c41691Jls6;
                    imu.A02 = function0;
                    imu.A03 = c43986KodA00;
                    ikn = imu;
                } else if (interfaceC44494Kxb instanceof KOW) {
                    C41691Jls c41691Jls7 = this.this$0;
                    AnonymousClass473 anonymousClass4734 = c41691Jls7.A00;
                    KOS kos = ((KOW) interfaceC44494Kxb).A00;
                    C41780JnQ c41780JnQ5 = c41691Jls7.A05;
                    Function0 function02 = this.$onOpenItemCTAClick;
                    AbstractC189058vW abstractC189058vW5 = c41691Jls7.A04;
                    C24750yX.A0H(anonymousClass4734, 1, kos);
                    C38576IQs c38576IQs = new C38576IQs();
                    c38576IQs.A00 = anonymousClass4734;
                    c38576IQs.A02 = kos;
                    c38576IQs.A03 = c41780JnQ5;
                    c38576IQs.A04 = function02;
                    c38576IQs.A01 = abstractC189058vW5;
                    ikn = c38576IQs;
                } else if (interfaceC44494Kxb instanceof C42862KOk) {
                    List list5 = ((C42862KOk) interfaceC44494Kxb).A00;
                    C41691Jls c41691Jls8 = this.this$0;
                    Function0 function03 = this.$onOpenItemCTAClick;
                    C24750yX.A0G(c41691Jls8, 2);
                    IM4 im4 = new IM4();
                    im4.A01 = list5;
                    im4.A00 = c41691Jls8;
                    im4.A02 = function03;
                    ikn = im4;
                } else if (interfaceC44494Kxb instanceof C42865KOn) {
                    C42865KOn c42865KOn = (C42865KOn) interfaceC44494Kxb;
                    long j = C38570IQl.A04;
                    C29Y c29y = C29X.A02;
                    C24750yX.A0H(c42865KOn, 1, c29y);
                    C38570IQl c38570IQl = new C38570IQl();
                    c38570IQl.A01 = c42865KOn;
                    c38570IQl.A00 = c29y;
                    ikn = c38570IQl;
                } else if (interfaceC44494Kxb instanceof C42863KOl) {
                    Integer num4 = IPM.A06;
                    C42863KOl c42863KOl = (C42863KOl) interfaceC44494Kxb;
                    C41691Jls c41691Jls9 = this.this$0;
                    C41780JnQ c41780JnQ6 = c41691Jls9.A05;
                    C36486HVd c36486HVd = new C36486HVd(15, interfaceC44494Kxb, this.$androidContext, c41691Jls9);
                    C24750yX.A0G(c42863KOl, 1);
                    IPM ipm = new IPM();
                    ipm.A01 = c42863KOl;
                    ipm.A00 = c41780JnQ6;
                    ipm.A02 = "RichResponseContainerCore";
                    ipm.A03 = c36486HVd;
                    ikn = ipm;
                } else {
                    if (!(interfaceC44494Kxb instanceof C42857KOf)) {
                        if (!(interfaceC44494Kxb instanceof C42864KOm) && !(interfaceC44494Kxb instanceof KOc)) {
                            if (interfaceC44494Kxb instanceof C42866KOo) {
                                if (this.$showDateInContainerIfExists) {
                                    C42866KOo c42866KOo = (C42866KOo) interfaceC44494Kxb;
                                    C41691Jls c41691Jls10 = this.this$0;
                                    AnonymousClass473 anonymousClass4735 = c41691Jls10.A00;
                                    C41780JnQ c41780JnQ7 = c41691Jls10.A05;
                                    InterfaceC44640Kzz interfaceC44640Kzz2 = c41691Jls10.A03;
                                    C43345Kdp c43345KdpA1L = interfaceC44640Kzz2 != null ? AbstractC36435HSq.A1L(interfaceC44640Kzz2, 52) : null;
                                    AbstractC93764aE.A0j(1, c42866KOo, anonymousClass4735, c41780JnQ7);
                                    IPF ipf = new IPF();
                                    ipf.A02 = c42866KOo;
                                    ipf.A00 = anonymousClass4735;
                                    ipf.A01 = c41780JnQ7;
                                    ipf.A03 = c43345KdpA1L;
                                    ikn = ipf;
                                }
                            } else if (interfaceC44494Kxb instanceof C159967ef) {
                                C41691Jls c41691Jls11 = this.this$0;
                                C41780JnQ c41780JnQ8 = c41691Jls11.A05;
                                if (c41780JnQ8.A06) {
                                    String str5 = ((C159967ef) interfaceC44494Kxb).A01;
                                    C43764Kkm c43764KkmA00 = C43764Kkm.A00(interfaceC44494Kxb, this.$androidContext, c41691Jls11, 31);
                                    C24750yX.A0G(str5, 1);
                                    IM2 im2 = new IM2();
                                    im2.A01 = str5;
                                    im2.A00 = c41780JnQ8;
                                    im2.A02 = c43764KkmA00;
                                    ikn = im2;
                                }
                            } else if ((interfaceC44494Kxb instanceof KOT) || (interfaceC44494Kxb instanceof C42856KOe)) {
                                C24750yX.A0G(this.this$0.A00, 0);
                            } else if (!(interfaceC44494Kxb instanceof C159947ed)) {
                                if (interfaceC44494Kxb instanceof KOb) {
                                    C41691Jls c41691Jls12 = this.this$0;
                                    AnonymousClass473 anonymousClass4736 = c41691Jls12.A00;
                                    KOb kOb = (KOb) interfaceC44494Kxb;
                                    C43744KkS c43744KkSA00 = C43744KkS.A00(c41691Jls12, 48);
                                    C24750yX.A0H(anonymousClass4736, 1, kOb);
                                    IM1 im1 = new IM1();
                                    im1.A00 = anonymousClass4736;
                                    im1.A01 = kOb;
                                    im1.A02 = c43744KkSA00;
                                    ikn = im1;
                                } else if (interfaceC44494Kxb instanceof KOU) {
                                    KOU kou = (KOU) interfaceC44494Kxb;
                                    AnonymousClass473 anonymousClass4737 = this.this$0.A00;
                                    C24750yX.A0H(kou, 1, anonymousClass4737);
                                    ILB ilb = new ILB();
                                    ilb.A01 = kou;
                                    ilb.A00 = anonymousClass4737;
                                    ikn = ilb;
                                } else if (interfaceC44494Kxb instanceof C159977eg) {
                                    if (C18N.A1X(C1CO.A0A(this.this$0.A00), 36325351627577647L)) {
                                        C159977eg c159977eg = (C159977eg) this.$content;
                                        C41691Jls c41691Jls13 = this.this$0;
                                        AnonymousClass473 anonymousClass4738 = c41691Jls13.A00;
                                        C41780JnQ c41780JnQ9 = c41691Jls13.A05;
                                        InterfaceC44640Kzz interfaceC44640Kzz3 = c41691Jls13.A03;
                                        AbstractC93764aE.A0j(1, c159977eg, c41780JnQ9, anonymousClass4738);
                                        IMV imv = new IMV();
                                        imv.A03 = c159977eg;
                                        imv.A02 = c41780JnQ9;
                                        imv.A00 = anonymousClass4738;
                                        imv.A01 = interfaceC44640Kzz3;
                                        ikn = imv;
                                    }
                                } else if (interfaceC44494Kxb instanceof C159957ee) {
                                    List list6 = ((C159957ee) interfaceC44494Kxb).A00;
                                    C41691Jls c41691Jls14 = this.this$0;
                                    C41780JnQ c41780JnQ10 = c41691Jls14.A05;
                                    C43655Kiz c43655Kiz = C43655Kiz.A00;
                                    C24750yX.A0G(list6, 1);
                                    IMT imt = new IMT();
                                    imt.A02 = list6;
                                    imt.A01 = c41780JnQ10;
                                    imt.A00 = c41691Jls14;
                                    imt.A03 = c43655Kiz;
                                    ikn = imt;
                                } else if (interfaceC44494Kxb instanceof C42859KOh) {
                                    String str6 = ((C42859KOh) interfaceC44494Kxb).A00;
                                    C41691Jls c41691Jls15 = this.this$0;
                                    C41780JnQ c41780JnQ11 = c41691Jls15.A05;
                                    AnonymousClass473 anonymousClass4739 = c41691Jls15.A00;
                                    EnumC40028Iys enumC40028Iys = c41780JnQ11.A02;
                                    boolean z7 = c41780JnQ11.A0A;
                                    C24750yX.A0G(anonymousClass4739, 3);
                                    C38478IMx c38478IMx = new C38478IMx();
                                    c38478IMx.A03 = str6;
                                    c38478IMx.A01 = c41780JnQ11;
                                    c38478IMx.A00 = anonymousClass4739;
                                    c38478IMx.A02 = enumC40028Iys;
                                    c38478IMx.A04 = z7;
                                    ikn = c38478IMx;
                                } else {
                                    if (!(interfaceC44494Kxb instanceof KOY)) {
                                        if (interfaceC44494Kxb instanceof C42858KOg) {
                                            return new IOD();
                                        }
                                        throw C18N.A16();
                                    }
                                    String str7 = ((KOY) interfaceC44494Kxb).A00;
                                    C24750yX.A0G(str7, 1);
                                    IKN ikn2 = new IKN();
                                    ikn2.A00 = str7;
                                    ikn = ikn2;
                                }
                            }
                        }
                        return obj;
                    }
                    Integer num5 = IPL.A06;
                    C42857KOf c42857KOf = (C42857KOf) interfaceC44494Kxb;
                    C41691Jls c41691Jls16 = this.this$0;
                    C41780JnQ c41780JnQ12 = c41691Jls16.A05;
                    C36486HVd c36486HVd2 = new C36486HVd(16, interfaceC44494Kxb, this.$androidContext, c41691Jls16);
                    C24750yX.A0G(c42857KOf, 1);
                    IPL ipl = new IPL();
                    ipl.A01 = c42857KOf;
                    ipl.A00 = c41780JnQ12;
                    ipl.A02 = "RichResponseContainerCore";
                    ipl.A03 = c36486HVd2;
                    ikn = ipl;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ikn;
            }
            c41691Jls = this.this$0;
            C42855KOd c42855KOd = (C42855KOd) interfaceC44494Kxb;
            c42860KOi = c42855KOd.A01;
            i = this.$sectionIndex;
            numValueOf = Integer.valueOf(c42855KOd.A00);
        }
        C41780JnQ c41780JnQ13 = c41691Jls.A05;
        obj = null;
        if (!c41780JnQ13.A09) {
            InterfaceC44493Kxa interfaceC44493Kxa2 = c41691Jls.A02;
            if (interfaceC44493Kxa2 != null) {
                C40937JYr c40937JYr = c42860KOi.A00;
                return interfaceC44493Kxa2.BIZ(numValueOf, c40937JYr.A00, c40937JYr.A01, i);
            }
            return obj;
        }
        InterfaceC44640Kzz interfaceC44640Kzz4 = c41691Jls.A03;
        JHO jhoBG7 = interfaceC44640Kzz4 != null ? interfaceC44640Kzz4.BG7() : null;
        C40937JYr c40937JYr2 = c42860KOi.A00;
        String str8 = c40937JYr2.A00;
        List list7 = c40937JYr2.A01;
        AnonymousClass473 anonymousClass47310 = c41691Jls.A00;
        EnumC40028Iys enumC40028Iys2 = c41780JnQ13.A02;
        boolean z8 = c41780JnQ13.A07;
        boolean z9 = c41780JnQ13.A0A;
        AbstractC22360AkL.A1N(str8, anonymousClass47310);
        IR3 ir3 = new IR3();
        ir3.A06 = str8;
        ir3.A07 = list7;
        ir3.A03 = c41780JnQ13;
        ir3.A00 = anonymousClass47310;
        ir3.A02 = interfaceC44640Kzz4;
        ir3.A01 = jhoBG7;
        ir3.A04 = enumC40028Iys2;
        ir3.A08 = z8;
        ir3.A09 = z9;
        ir3.A05 = numValueOf;
        ikn = ir3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ikn;
    }
}
