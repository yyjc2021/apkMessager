package p000X;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.stickers.model.Sticker;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import com.google.common.base.Preconditions;
import java.util.EnumMap;
import java.util.List;

/* loaded from: classes8.dex */
public final class K0Q implements View.OnLongClickListener {

    /* renamed from: $t */
    public final int f2323$t;
    public final Object A00;

    public K0Q(Object obj, int i) {
        this.f2323$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        int i;
        C40262J7d c40262J7d;
        FbUserSession fbUserSession;
        Sticker sticker;
        JOX jox;
        switch (this.f2323$t) {
            case 0:
                C37606Htf c37606Htf = (C37606Htf) this.A00;
                List list = C44C.A0J;
                C40609JLa c40609JLa = c37606Htf.A04;
                if (c40609JLa != null && c37606Htf.A05 != null) {
                    C24750yX.A0F(c40609JLa);
                    C42527KAz c42527KAz = c37606Htf.A05;
                    if (c42527KAz == null) {
                        throw AnonymousClass001.A0O();
                    }
                    JLZ jlz = c40609JLa.A00.A02;
                    if (jlz != null) {
                        if (jlz.A00.A04 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C180188dd c180188dd = c42527KAz.A00.A03;
                        if (c180188dd != null) {
                            c180188dd.A00();
                            return true;
                        }
                    }
                }
                return false;
            case 1:
                K4Y k4y = (K4Y) this.A00;
                CallerContext callerContext = K4Y.A0Q;
                if (k4y.A0A != null) {
                    Preconditions.checkNotNull(k4y.A0F);
                    JQ1 jq1 = k4y.A0A;
                    MediaResource mediaResource = k4y.A0F;
                    C40821JTx c40821JTxA00 = K4Y.A00(k4y);
                    HtT htT = jq1.A01;
                    List list2 = C44C.A0J;
                    Preconditions.checkNotNull(htT.A03);
                    boolean z = htT.A03.A0B;
                    boolean zA1S = AnonymousClass001.A1S(mediaResource.A0M);
                    JMA jma = htT.A02;
                    if (jma != null && z && !zA1S) {
                        C37520HsF c37520HsF = jma.A00;
                        List list3 = c37520HsF.A0K;
                        if (list3.isEmpty() || (list3.size() == 1 && list3.contains(mediaResource))) {
                            InterfaceC44606KzQ interfaceC44606KzQ = c37520HsF.A0C;
                            if (interfaceC44606KzQ == null) {
                                return true;
                            }
                            interfaceC44606KzQ.CUe(c40821JTxA00, mediaResource);
                            return true;
                        }
                    }
                }
                return false;
            case 2:
                K4X k4x = (K4X) this.A00;
                C2C8 c2c8 = K4X.A0F;
                JQ5 jq5 = k4x.A0A;
                if (jq5 != null) {
                    C37594HtS c37594HtS = jq5.A01;
                    List list4 = C44C.A0J;
                    C41631Jkm c41631Jkm = c37594HtS.A05;
                    FbUserSession fbUserSession2 = jq5.A00;
                    if (c41631Jkm.A00 != null) {
                        C41631Jkm.A00(c41631Jkm);
                        return true;
                    }
                    C273418w.A0J(c41631Jkm.A06, KJX.A01(c41631Jkm, 8), Kb3.A00(ECH.A0p(c41631Jkm.A04), fbUserSession2, c41631Jkm, 2));
                    return true;
                }
                return false;
            case 3:
                EMP emp = (EMP) this.A00;
                EME eme = emp.A0B;
                C24750yX.A0G(emp.A02, 0);
                C18N.A1I(C273418w.A0A(eme.A00), AbstractC33629Fso.A01, !eme.A00());
                return true;
            case 4:
                i = 0;
                C24750yX.A0G(view, 0);
                C39066Ifc c39066Ifc = (C39066Ifc) this.A00;
                String str = C39066Ifc.__redex_internal_original_name;
                c40262J7d = c39066Ifc.A06;
                if (c40262J7d == null) {
                    return true;
                }
                fbUserSession = c39066Ifc.A01;
                C24750yX.A0G(fbUserSession, i);
                sticker = c40262J7d.A05;
                if (!C5x9.A01(sticker)) {
                    C273418w.A0G(c40262J7d.A03);
                }
                jox = c40262J7d.A04;
                if (jox != null) {
                    return true;
                }
                int i2 = c40262J7d.A00;
                C24750yX.A0G(sticker, 2);
                if (!C5x9.A01(sticker)) {
                    C273418w.A0G(jox.A00.A03);
                }
                EnumMap enumMap = new EnumMap(EnumC146436sZ.class);
                EnumC146436sZ enumC146436sZ = EnumC146436sZ.A0A;
                C37489Hrk c37489Hrk = jox.A00;
                enumMap.put((EnumMap) enumC146436sZ, (EnumC146436sZ) new C28468DbJ(i2, i, c37489Hrk));
                if (c37489Hrk.A0H == CKJ.A03) {
                    enumMap.put((EnumMap) EnumC146436sZ.A07, (EnumC146436sZ) new KI5(fbUserSession, c37489Hrk));
                }
                C146426sY c146426sY = c37489Hrk.A0E;
                Context context = c37489Hrk.A00;
                c146426sY.A03(context, view, null, c37489Hrk.A01, sticker, c37489Hrk.A0G, c37489Hrk.A0H, enumMap, C43474Kg3.A00);
                C0X0 c0x0 = c37489Hrk.A01;
                if (c0x0 != null) {
                    c146426sY.A02(context, view, null, c0x0, sticker, c37489Hrk.A0G, c37489Hrk.A0H);
                }
                InterfaceC44608KzS interfaceC44608KzS = c37489Hrk.A0B;
                if (interfaceC44608KzS == null) {
                    return true;
                }
                interfaceC44608KzS.CWf(sticker, c37489Hrk.A0I, i2);
                return true;
            case 5:
                i = 0;
                C24750yX.A0G(view, 0);
                C39065Ifb c39065Ifb = (C39065Ifb) this.A00;
                List list5 = C44C.A0J;
                c40262J7d = c39065Ifb.A06;
                if (c40262J7d == null) {
                    return true;
                }
                fbUserSession = c39065Ifb.A02;
                C24750yX.A0G(fbUserSession, i);
                sticker = c40262J7d.A05;
                if (!C5x9.A01(sticker)) {
                }
                jox = c40262J7d.A04;
                if (jox != null) {
                }
                break;
            case 6:
                SplitFieldCodeInputView splitFieldCodeInputView = (SplitFieldCodeInputView) this.A00;
                if (splitFieldCodeInputView.A06 == null) {
                    PopupWindow popupWindow = new PopupWindow(splitFieldCodeInputView.getContext(), (AttributeSet) null, R.attr.textSelectHandleWindowStyle);
                    splitFieldCodeInputView.A06 = popupWindow;
                    popupWindow.setWidth(-2);
                    splitFieldCodeInputView.A06.setHeight(-2);
                    View viewInflate = splitFieldCodeInputView.A04.inflate(C01932._name_removed__res_0x7f1e0746, (ViewGroup) null);
                    View viewFindViewById = viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b150c);
                    AnonymousClass066.A00(viewFindViewById);
                    ((TextView) viewFindViewById).setText(2132020143);
                    K07.A01(viewFindViewById, splitFieldCodeInputView, 67);
                    splitFieldCodeInputView.A06.setBackgroundDrawable(AbstractC22352AkD.A06(0));
                    splitFieldCodeInputView.A06.setFocusable(true);
                    splitFieldCodeInputView.A06.setOutsideTouchable(true);
                    splitFieldCodeInputView.A06.setContentView(viewInflate);
                }
                splitFieldCodeInputView.A06.showAsDropDown(view);
                return true;
            default:
                return false;
        }
    }

    public K0Q(C39065Ifb c39065Ifb) {
        this.f2323$t = 5;
        this.A00 = c39065Ifb;
    }

    public K0Q(C39066Ifc c39066Ifc) {
        this.f2323$t = 4;
        this.A00 = c39066Ifc;
    }
}
