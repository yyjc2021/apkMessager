package p000X;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.stickers.model.Sticker;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Gkg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35106Gkg implements InterfaceC21950Ad9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ Fragment A02;
    public final /* synthetic */ C0X0 A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ C146426sY A05;
    public final /* synthetic */ Sticker A06;
    public final /* synthetic */ InterfaceC22548AnS A07;
    public final /* synthetic */ CKJ A08;
    public final /* synthetic */ EnumMap A09;
    public final /* synthetic */ List A0A;

    public C35106Gkg(Context context, View view, Fragment fragment, C0X0 c0x0, FbUserSession fbUserSession, C146426sY c146426sY, Sticker sticker, InterfaceC22548AnS interfaceC22548AnS, CKJ ckj, EnumMap enumMap, List list) {
        this.A00 = context;
        this.A01 = view;
        this.A08 = ckj;
        this.A02 = fragment;
        this.A05 = c146426sY;
        this.A04 = fbUserSession;
        this.A06 = sticker;
        this.A03 = c0x0;
        this.A07 = interfaceC22548AnS;
        this.A09 = enumMap;
        this.A0A = list;
    }

    @Override // p000X.InterfaceC21950Ad9
    public final boolean CEl(MenuDialogItem menuDialogItem, Object obj) {
        Object next;
        C24750yX.A0G(menuDialogItem, 0);
        Context context = this.A00;
        InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(context);
        View viewA0B = this.A01;
        inputMethodManagerA07.hideSoftInputFromWindow(viewA0B.getWindowToken(), 0);
        if (!AbstractC31971Xk.A00(viewA0B.getRootView().getContext()) && this.A08 != CKJ.A04) {
            viewA0B = ECF.A0B(this.A02.requireActivity());
            C24750yX.A0F(viewA0B);
        }
        C146426sY c146426sY = this.A05;
        Sticker sticker = this.A06;
        C0X0 c0x0 = this.A03;
        InterfaceC22548AnS interfaceC22548AnS = this.A07;
        EnumMap enumMap = this.A09;
        List list = this.A0A;
        InterfaceC164747mh interfaceC164747mh = c146426sY.A00;
        if (interfaceC164747mh != null) {
            interfaceC164747mh.ARn();
        }
        viewA0B.getRootView().getOverlay().clear();
        EnumC146436sZ[] enumC146436sZArrValues = EnumC146436sZ.values();
        int i = menuDialogItem.A02;
        HOY hoy = (HOY) enumMap.get(enumC146436sZArrValues[i]);
        if (hoy == null) {
            EnumC146436sZ enumC146436sZ = EnumC146436sZ.values()[i];
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((C31749Erp) next).A02 == enumC146436sZ) {
                    break;
                }
            }
            C31749Erp c31749Erp = (C31749Erp) next;
            if (c31749Erp == null || (hoy = c31749Erp.A01) == null) {
                return true;
            }
        }
        hoy.CEo(context, viewA0B, c0x0, sticker, interfaceC22548AnS);
        return true;
    }
}
