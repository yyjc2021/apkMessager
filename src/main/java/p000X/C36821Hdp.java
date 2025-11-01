package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: X.Hdp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36821Hdp extends AbstractC36820Hdo {
    public C41587Jk3 A00;
    public final Handler A01;
    public final C118825ig A02;
    public final HTZ A03;

    public C36821Hdp(C118825ig c118825ig, HTZ htz, int i) {
        super(new C36826Hdv(i));
        this.A00 = null;
        this.A02 = c118825ig;
        this.A03 = htz;
        this.A01 = new HandlerC36827Hdw(Looper.getMainLooper(), this, 0);
        if (HYL.A0A(c118825ig)) {
            this.A00 = new C41587Jk3(c118825ig);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00be A[Catch: Ith -> 0x00c4, all -> 0x01a5, TryCatch #1 {Ith -> 0x00c4, blocks: (B:35:0x00a8, B:38:0x00b6, B:40:0x00c1, B:39:0x00be), top: B:85:0x00a8, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ec  */
    @Override // p000X.C4K7
    /* renamed from: A0J, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bro(C88974Cx c88974Cx, int i) {
        boolean z;
        StringBuilder sbA0k;
        String str;
        String strA0e;
        String strA0E;
        int iIntValue;
        int i2;
        C22960AuX c22960AuXA0A;
        int iIntValue2;
        int i3;
        C36825Hdu c36825Hdu = (C36825Hdu) super.A03.get(i);
        if (AbstractC40851qU.A01.Bc3() && c36825Hdu.A00.A02.get() != -1) {
            HY0.A00();
        }
        RecyclerView recyclerView = super.A02;
        if (recyclerView != null) {
            AbstractC882949k abstractC882949k = recyclerView.A0K;
            ViewGroup.LayoutParams layoutParams = null;
            if (abstractC882949k != null) {
                C36826Hdv c36826Hdv = this.A04;
                if (((AbstractC36820Hdo) this).A01 != -1) {
                    HTZ htz = ((C36825Hdu) super.A03.get(i)).A01;
                    int i4 = ((AbstractC36820Hdo) this).A01;
                    int i5 = ((AbstractC36820Hdo) this).A00;
                    int i6 = c36826Hdv.A00;
                    layoutParams = i6 == 1 ? new ViewGroup.LayoutParams(-1, -2) : new ViewGroup.LayoutParams(-2, -1);
                    if (htz.B0l(132) != null && htz.B0l(132).A05 == 13366) {
                        HTZ htzB0l = htz.B0l(132);
                        String strA0I = htzB0l.A0I();
                        if (i6 != 0 || strA0I == null) {
                            strA0E = htzB0l.A0E();
                            if (i6 == 1 && strA0E != null) {
                                try {
                                    C22960AuX c22960AuXA0A2 = AbstractC22737Aql.A0A(strA0E);
                                    iIntValue = c22960AuXA0A2.A01.intValue();
                                    if (iIntValue != 0) {
                                        i2 = (int) c22960AuXA0A2.A00;
                                    } else if (iIntValue == 1) {
                                        i2 = (int) ((c22960AuXA0A2.A00 * i5) / 100.0d);
                                    }
                                    layoutParams.height = i2;
                                } catch (C39712Ith unused) {
                                    AbstractC36971HgL.A02("CollectionLayoutParamsProvider", AbstractC10760Rg.A0Z(AbstractC22351AkC.A00(301), strA0E));
                                }
                            }
                        } else {
                            try {
                                c22960AuXA0A = AbstractC22737Aql.A0A(strA0I);
                                iIntValue2 = c22960AuXA0A.A01.intValue();
                            } catch (C39712Ith unused2) {
                                AbstractC36971HgL.A02("CollectionLayoutParamsProvider", AbstractC10760Rg.A0Z(AbstractC22351AkC.A00(302), strA0I));
                            }
                            if (iIntValue2 != 0) {
                                if (iIntValue2 == 1) {
                                    i3 = (int) ((c22960AuXA0A.A00 * i4) / 100.0d);
                                }
                                strA0E = htzB0l.A0E();
                                if (i6 == 1) {
                                    C22960AuX c22960AuXA0A22 = AbstractC22737Aql.A0A(strA0E);
                                    iIntValue = c22960AuXA0A22.A01.intValue();
                                    if (iIntValue != 0) {
                                    }
                                    layoutParams.height = i2;
                                }
                            } else {
                                i3 = (int) c22960AuXA0A.A00;
                            }
                            layoutParams.width = i3;
                            strA0E = htzB0l.A0E();
                            if (i6 == 1) {
                            }
                        }
                    }
                    c88974Cx.A0I.setLayoutParams(layoutParams);
                }
                List list = C44C.A0J;
                if (c88974Cx.A03) {
                    if (layoutParams == null) {
                        c88974Cx.A0I.setLayoutParams(abstractC882949k.A1M());
                    }
                } else {
                    z = layoutParams != null;
                }
                List list2 = C44C.A0J;
                c88974Cx.A03 = z;
                C36819Hdn c36819Hdn = ((C36825Hdu) super.A03.get(i)).A00;
                KeyEvent.Callback callback = c88974Cx.A0I;
                ((L6O) callback).D40(((C36667HbG) c36819Hdn.A00()).A01);
                c88974Cx.A02 = super.A03.get(i);
                ((C875045l) callback).A00 = c36825Hdu.A01.A04;
                if (AbstractC28661Fr.A01) {
                    return;
                }
                C36667HbG c36667HbGA02 = c36825Hdu.A00.A02();
                if (c36667HbGA02 == null) {
                    strA0e = "RenderResult is null after Binding item in the collection";
                } else {
                    C2IB c2ib = c36667HbGA02.A01;
                    HTZ htz2 = this.A03;
                    if (AbstractC22843Asb.A00(htz2) == 0 && c2ib.A01() > ((AbstractC36820Hdo) this).A01 * 3) {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Item in the collection is too wide");
                        String strA0D = htz2.A0D();
                        sbA0k.append((strA0D == null || strA0D.length() == 0) ? "" : AbstractC10760Rg.A0Z(" Custom Tracing Id: ", strA0D));
                        str = " This will lead to OOMs and poor performance. Use Flipper's UI Debugger to debug.See https://www.internalfb.com/intern/staticdocs/bloks/docs/bloks_standard_library/components/collection_v2#performance-considerations";
                    } else {
                        if (AbstractC22843Asb.A00(htz2) != 1 || c2ib.A00() <= ((AbstractC36820Hdo) this).A00 * 3) {
                            return;
                        }
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Item in the collection is too high");
                        String strA0D2 = htz2.A0D();
                        sbA0k.append((strA0D2 == null || strA0D2.length() == 0) ? "" : AbstractC10760Rg.A0Z(" Custom Tracing Id: ", strA0D2));
                        str = " This will lead to OOMs and poor performance. Use Flipper's UI Debugger to debug.See https://www.internalfb.com/intern/staticdocs/bloks/docs/bloks_standard_library/components/collection_v2#performance-considerations.";
                    }
                    strA0e = AnonymousClass001.A0e(str, sbA0k);
                }
                AbstractC36971HgL.A01(this.A02, "BloksCollection", strA0e, null, 0, true);
                return;
            }
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0E(C44C c44c) {
        InterfaceC44543KyP interfaceC44543KyPA0C;
        C36825Hdu c36825Hdu;
        C36825Hdu c36825Hdu2;
        C88974Cx c88974Cx = (C88974Cx) c44c;
        C41587Jk3 c41587Jk3 = this.A00;
        if (c41587Jk3 != null) {
            C24750yX.A0G(c88974Cx, 0);
            c41587Jk3.A00.A0D(((C36825Hdu) c88974Cx.A02).A01.A04, c88974Cx);
            c88974Cx.A05 = true;
            if (c88974Cx.A04 && (c36825Hdu = c88974Cx.A01) != null && (c36825Hdu2 = c88974Cx.A00) != null) {
                HYP hypA04 = HYL.A04(c41587Jk3.A01);
                C2IO.A02("Evaluation Context can only be gotten from the UI Thread");
                C41973Jsq c41973Jsq = hypA04.A07;
                if (c41973Jsq != null) {
                    c88974Cx.A04 = false;
                    c88974Cx.A01 = null;
                    c88974Cx.A00 = null;
                    if (C41587Jk3.A00(c88974Cx, c36825Hdu2, c36825Hdu, c41973Jsq)) {
                        View view = c88974Cx.A0I;
                        C24750yX.A0K(view, "null cannot be cast to non-null type com.instagram.common.bloks.BloksRenderTreeHostView");
                        ((AbstractC36581HZq) view).D40(((C36667HbG) c36825Hdu.A00.A00()).A01);
                    }
                }
            }
        }
        HTZ htzB0l = ((C36825Hdu) c88974Cx.A02).A01.B0l(132);
        if (htzB0l == null || htzB0l.A05 != 13366 || (interfaceC44543KyPA0C = htzB0l.A0C()) == null) {
            return;
        }
        HY0.A00();
        C18N.A1C(this.A01, interfaceC44543KyPA0C, 0);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0F(C44C c44c) {
        C88974Cx c88974Cx = (C88974Cx) c44c;
        C41587Jk3 c41587Jk3 = this.A00;
        if (c41587Jk3 != null) {
            C24750yX.A0G(c88974Cx, 0);
            c41587Jk3.A00.A0B(((C36825Hdu) c88974Cx.A02).A01.A04);
            c88974Cx.A04 = false;
            c88974Cx.A05 = false;
            c88974Cx.A01 = null;
            c88974Cx.A00 = null;
            c88974Cx.A02 = null;
        }
        ((L6O) c88974Cx.A0I).D40(null);
        c88974Cx.A02 = null;
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void A0H(C44C c44c) {
        InterfaceC44543KyP interfaceC44543KyPAnO;
        C88974Cx c88974Cx = (C88974Cx) c44c;
        if (this.A00 != null) {
            C24750yX.A0G(c88974Cx, 0);
            c88974Cx.A05 = false;
        }
        HTZ htzB0l = ((C36825Hdu) c88974Cx.A02).A01.B0l(132);
        if (htzB0l == null || htzB0l.A05 != 13366 || (interfaceC44543KyPAnO = htzB0l.AnO(40)) == null) {
            return;
        }
        HY0.A00();
        C18N.A1C(this.A01, interfaceC44543KyPAnO, 0);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        C24750yX.A0G(context, 1);
        C875045l c875045l = new C875045l(context);
        c875045l.A00 = -1L;
        C88974Cx c88974Cx = new C88974Cx(c875045l);
        c88974Cx.A03 = false;
        return c88974Cx;
    }
}
