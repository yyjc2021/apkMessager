package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.messaging.business.commerce.model.retail.ReceiptCancellation;
import com.facebook.messaging.business.commerce.model.retail.RetailAddress;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.6hI */
/* loaded from: classes4.dex */
public final class C140246hI extends AEU {
    public Context A00;
    public C40898JXb A01;
    public C06I A02;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        Context context = this.A00;
        C39232Ik2 c39232Ik2 = new C39232Ik2(context, null, 0);
        c39232Ik2.A06 = (C41674JlY) AbstractC272018e.A05(115130);
        c39232Ik2.A0D(C01932._name_removed__res_0x7f1e0560);
        J39 j39 = new J39();
        Preconditions.checkNotNull(context);
        j39.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39232Ik2.A07 = j39;
        c39232Ik2.A04 = (LinearLayout) AbstractC07540Bh.A02(c39232Ik2, R.id._name_removed__res_0x7f0b04ba);
        c39232Ik2.A03 = AbstractC07540Bh.A02(c39232Ik2, R.id._name_removed__res_0x7f0b04e1);
        c39232Ik2.A02 = AbstractC07540Bh.A02(c39232Ik2, R.id._name_removed__res_0x7f0b04e2);
        c39232Ik2.A0E = AbstractC93764aE.A0P(c39232Ik2, R.id._name_removed__res_0x7f0b04e3);
        c39232Ik2.A00 = AbstractC07540Bh.A02(c39232Ik2, R.id._name_removed__res_0x7f0b04df);
        c39232Ik2.A01 = AbstractC07540Bh.A02(c39232Ik2, R.id._name_removed__res_0x7f0b04e0);
        c39232Ik2.A05 = (FbDraweeView) AbstractC07540Bh.A02(c39232Ik2, R.id._name_removed__res_0x7f0b04ea);
        c39232Ik2.A09 = AbstractC93764aE.A0P(c39232Ik2, R.id._name_removed__res_0x7f0b04eb);
        c39232Ik2.A0A = AbstractC93764aE.A0P(c39232Ik2, R.id._name_removed__res_0x7f0b04ec);
        c39232Ik2.A0C = AbstractC93764aE.A0P(c39232Ik2, R.id._name_removed__res_0x7f0b04bf);
        c39232Ik2.A0B = AbstractC93764aE.A0P(c39232Ik2, R.id._name_removed__res_0x7f0b04be);
        c39232Ik2.A0G = AbstractC93764aE.A0P(c39232Ik2, R.id._name_removed__res_0x7f0b04ed);
        c39232Ik2.A0F = AbstractC93764aE.A0P(c39232Ik2, R.id._name_removed__res_0x7f0b04ee);
        c39232Ik2.A0D = AbstractC93764aE.A0P(c39232Ik2, R.id._name_removed__res_0x7f0b04b9);
        c39232Ik2.A0H = ImmutableList.m412of((Object) AbstractC07540Bh.A02(c39232Ik2, R.id._name_removed__res_0x7f0b04bb), (Object) AbstractC07540Bh.A02(c39232Ik2, R.id._name_removed__res_0x7f0b04bc));
        c39232Ik2.A08 = AbstractC93754aD.A0e(c39232Ik2, R.id._name_removed__res_0x7f0b04e9);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C7LK c7lk = new C7LK(c39232Ik2);
        c7lk.A00 = c39232Ik2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7lk;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x01c4 A[EDGE_INSN: B:336:0x01c4->B:251:0x01c4 BREAK  A[LOOP:0: B:207:0x00c8->B:230:0x015e], SYNTHETIC] */
    @Override // p000X.AEU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) throws Resources.NotFoundException {
        String str;
        Receipt receipt;
        String string;
        Context context;
        int i;
        CommerceBubbleModel commerceBubbleModel;
        LogoImage logoImage;
        boolean zIsEmpty;
        String str2;
        boolean z;
        boolean z2;
        int i2;
        ImmutableList immutableList;
        CommerceBubbleModel commerceBubbleModel2;
        CommerceBubbleModel commerceBubbleModel3;
        int dimension;
        CommerceBubbleModel commerceBubbleModel4;
        String str3;
        RetailAddress retailAddress;
        String str4;
        int i3;
        Object[] objArr;
        ImmutableList immutableListAum;
        Receipt receipt2;
        Preconditions.checkNotNull(interfaceC22304AjR);
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        Preconditions.checkNotNull(c118265hNBG0);
        I8V i8vBHs = c118265hNBG0.BHs();
        Preconditions.checkNotNull(i8vBHs);
        C39232Ik2 c39232Ik2 = ((C7LK) jo0).A00;
        I8V i8vA02 = I8V.A02(i8vBHs);
        if (i8vA02 != null) {
            CommerceData commerceDataA00 = JDS.A00(i8vA02);
            Preconditions.checkNotNull(commerceDataA00);
            CommerceBubbleModel commerceBubbleModel5 = commerceDataA00.A00;
            if (commerceBubbleModel5 != null) {
                J39 j39 = c39232Ik2.A07;
                j39.A01 = commerceBubbleModel5;
                Integer numBLW = commerceBubbleModel5.BLW();
                Integer num = C0RG.A01;
                if (numBLW == num) {
                    context = j39.A00;
                    i = 2132020257;
                } else if (numBLW == C0RG.A0C) {
                    int size = commerceBubbleModel5.Aum().size();
                    context = j39.A00;
                    i = 2132020251;
                    if (size == 1) {
                        i = 2132020250;
                    }
                } else {
                    string = null;
                    commerceBubbleModel = j39.A01;
                    if (commerceBubbleModel == null) {
                        logoImage = null;
                        ImmutableList immutableList2 = c39232Ik2.A0H;
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((View) immutableList2.get(0)).getLayoutParams();
                        Resources resources = c39232Ik2.getResources();
                        int dimension2 = (int) resources.getDimension(C01882._name_removed__res_0x7f19001b);
                        zIsEmpty = TextUtils.isEmpty(string);
                        BetterTextView betterTextView = c39232Ik2.A0E;
                        if (zIsEmpty) {
                            betterTextView.setVisibility(8);
                            c39232Ik2.A02.setVisibility(8);
                            marginLayoutParams.setMargins(dimension2, 0, dimension2, 0);
                        } else {
                            betterTextView.setVisibility(0);
                            c39232Ik2.A02.setVisibility(0);
                            betterTextView.setText(string);
                            marginLayoutParams.setMargins(dimension2, dimension2, dimension2, 0);
                        }
                        ((View) immutableList2.get(0)).setLayoutParams(marginLayoutParams);
                        C43961wV c43961wV = c39232Ik2.A08;
                        CommerceBubbleModel commerceBubbleModel6 = j39.A01;
                        str2 = (commerceBubbleModel6 == null || commerceBubbleModel6.BLW() != num) ? null : ((Receipt) commerceBubbleModel6).A0F;
                        Preconditions.checkNotNull(c43961wV);
                        if (TextUtils.isEmpty(str2)) {
                            ((TextView) c43961wV.A01()).setText(str2);
                            c43961wV.A04();
                            z = true;
                        } else {
                            c43961wV.A03();
                            z = false;
                            z2 = true;
                            if (!c39232Ik2.A06.A01(C39232Ik2.A0I, c39232Ik2.A05, logoImage)) {
                            }
                            if (!zIsEmpty || z2 || z) {
                                c39232Ik2.A03.setVisibility(0);
                            } else {
                                c39232Ik2.A03.setVisibility(8);
                            }
                            CommerceBubbleModel commerceBubbleModel7 = c39232Ik2.A07.A01;
                            ImmutableList immutableListAum2 = commerceBubbleModel7 == null ? commerceBubbleModel7.Aum() : ImmutableList.m410of();
                            i2 = 0;
                            while (true) {
                                immutableList = c39232Ik2.A0H;
                                if (i2 < immutableList.size()) {
                                    break;
                                }
                                PlatformGenericAttachmentItem platformGenericAttachmentItem = i2 < immutableListAum2.size() ? (PlatformGenericAttachmentItem) immutableListAum2.get(i2) : null;
                                View view = (View) immutableList.get(i2);
                                if (platformGenericAttachmentItem != null) {
                                    view.setVisibility(0);
                                    FbDraweeView fbDraweeView = (FbDraweeView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b04b6);
                                    Uri uri = platformGenericAttachmentItem.A03;
                                    if (uri != null) {
                                        fbDraweeView.A08(uri, C39232Ik2.A0I);
                                        fbDraweeView.setVisibility(0);
                                    } else {
                                        fbDraweeView.setVisibility(8);
                                    }
                                    ((TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b04e7)).setText(platformGenericAttachmentItem.A0G);
                                    TextView textView = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b04e4);
                                    String str5 = platformGenericAttachmentItem.A0B;
                                    textView.setVisibility(TextUtils.isEmpty(str5) ? 8 : 0);
                                    textView.setText(TextUtils.isEmpty(str5) ? "" : str5);
                                    TextView textView2 = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b04e5);
                                    String str6 = platformGenericAttachmentItem.A0C;
                                    textView2.setVisibility(TextUtils.isEmpty(str6) ? 8 : 0);
                                    textView2.setText(TextUtils.isEmpty(str6) ? "" : str6);
                                    AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b04e6).setVisibility(8);
                                } else {
                                    view.setVisibility(8);
                                }
                                i2++;
                            }
                            commerceBubbleModel2 = c39232Ik2.A07.A01;
                            if (commerceBubbleModel2 != null || (immutableListAum = commerceBubbleModel2.Aum()) == null) {
                                c39232Ik2.A0D.setVisibility(8);
                                J39 j392 = c39232Ik2.A07;
                                CommerceBubbleModel commerceBubbleModel8 = j392.A01;
                                String str7 = (commerceBubbleModel8 == null || commerceBubbleModel8.BLW() != num) ? null : ((Receipt) commerceBubbleModel8).A0I;
                                BetterTextView betterTextView2 = c39232Ik2.A0A;
                                betterTextView2.setText(str7);
                                betterTextView2.setVisibility(TextUtils.isEmpty(str7) ? 8 : 0);
                                c39232Ik2.A09.setVisibility(TextUtils.isEmpty(str7) ? 8 : 0);
                                commerceBubbleModel3 = j392.A01;
                                String string2 = null;
                                if (commerceBubbleModel3 != null && commerceBubbleModel3.BLW() == num && (retailAddress = ((Receipt) commerceBubbleModel3).A05) != null) {
                                    str4 = retailAddress.A06;
                                    if (!TextUtils.isEmpty(str4)) {
                                        String str8 = retailAddress.A02;
                                        if (!TextUtils.isEmpty(str8)) {
                                            String str9 = retailAddress.A05;
                                            if (!TextUtils.isEmpty(str9)) {
                                                String str10 = retailAddress.A07;
                                                boolean zIsEmpty2 = TextUtils.isEmpty(str10);
                                                Resources resources2 = j392.A00.getResources();
                                                if (zIsEmpty2) {
                                                    i3 = 2132020247;
                                                    objArr = new Object[]{str4, str8, str9};
                                                } else {
                                                    i3 = 2132020248;
                                                    objArr = new Object[]{str4, str10, str8, str9};
                                                }
                                                string2 = resources2.getString(i3, objArr);
                                            }
                                        }
                                    }
                                }
                                BetterTextView betterTextView3 = c39232Ik2.A0B;
                                betterTextView3.setText(string2);
                                betterTextView3.setVisibility(TextUtils.isEmpty(string2) ? 8 : 0);
                                c39232Ik2.A0C.setVisibility(TextUtils.isEmpty(string2) ? 8 : 0);
                                J39 j393 = c39232Ik2.A07;
                                CommerceBubbleModel commerceBubbleModel9 = j393.A01;
                                ImmutableList immutableListAum3 = commerceBubbleModel9 == null ? commerceBubbleModel9.Aum() : null;
                                dimension = (int) resources.getDimension(C01882._name_removed__res_0x7f19001b);
                                commerceBubbleModel4 = j393.A01;
                                if (commerceBubbleModel4 != null || immutableListAum3 == null || commerceBubbleModel4.BLW() == C0RG.A0C) {
                                    c39232Ik2.A00.setVisibility(8);
                                    c39232Ik2.A01.setVisibility(8);
                                    c39232Ik2.A04.setPadding(0, 0, 0, dimension);
                                } else {
                                    c39232Ik2.A04.setPadding(0, 0, 0, 0);
                                    c39232Ik2.A00.setVisibility(0);
                                    View view2 = c39232Ik2.A01;
                                    view2.setVisibility(0);
                                    BetterTextView betterTextView4 = c39232Ik2.A0G;
                                    CommerceBubbleModel commerceBubbleModel10 = j393.A01;
                                    betterTextView4.setText((commerceBubbleModel10 == null || commerceBubbleModel10.BLW() != num) ? "" : j393.A00.getString(2132020256));
                                    BetterTextView betterTextView5 = c39232Ik2.A0F;
                                    CommerceBubbleModel commerceBubbleModel11 = j393.A01;
                                    if (commerceBubbleModel11 == null || commerceBubbleModel11.BLW() != num || (str3 = ((Receipt) commerceBubbleModel11).A0C) == null) {
                                        str3 = "";
                                    }
                                    betterTextView5.setText(str3);
                                    int size2 = immutableListAum3.size();
                                    int size3 = c39232Ik2.A0H.size();
                                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                                    if (size2 > size3) {
                                        marginLayoutParams2.setMargins(dimension, (int) resources.getDimension(C01882._name_removed__res_0x7f19001b), dimension, 0);
                                    } else {
                                        marginLayoutParams2.setMargins(dimension, dimension, dimension, 0);
                                    }
                                    view2.setLayoutParams(marginLayoutParams2);
                                }
                            } else {
                                int size4 = immutableListAum.size();
                                ImmutableList immutableList3 = c39232Ik2.A0H;
                                if (size4 > immutableList3.size()) {
                                    BetterTextView betterTextView6 = c39232Ik2.A0D;
                                    betterTextView6.setVisibility(0);
                                    betterTextView6.setText(StringLocaleUtil.A00(resources.getString(2132020255), AnonymousClass001.A1Z(immutableListAum.size() - immutableList3.size())));
                                }
                                J39 j3922 = c39232Ik2.A07;
                                CommerceBubbleModel commerceBubbleModel82 = j3922.A01;
                                if (commerceBubbleModel82 == null) {
                                    BetterTextView betterTextView22 = c39232Ik2.A0A;
                                    betterTextView22.setText(str7);
                                    betterTextView22.setVisibility(TextUtils.isEmpty(str7) ? 8 : 0);
                                    c39232Ik2.A09.setVisibility(TextUtils.isEmpty(str7) ? 8 : 0);
                                    commerceBubbleModel3 = j3922.A01;
                                    String string22 = null;
                                    if (commerceBubbleModel3 != null) {
                                        str4 = retailAddress.A06;
                                        if (!TextUtils.isEmpty(str4)) {
                                        }
                                    }
                                    BetterTextView betterTextView32 = c39232Ik2.A0B;
                                    betterTextView32.setText(string22);
                                    betterTextView32.setVisibility(TextUtils.isEmpty(string22) ? 8 : 0);
                                    c39232Ik2.A0C.setVisibility(TextUtils.isEmpty(string22) ? 8 : 0);
                                    J39 j3932 = c39232Ik2.A07;
                                    CommerceBubbleModel commerceBubbleModel92 = j3932.A01;
                                    if (commerceBubbleModel92 == null) {
                                    }
                                    dimension = (int) resources.getDimension(C01882._name_removed__res_0x7f19001b);
                                    commerceBubbleModel4 = j3932.A01;
                                    if (commerceBubbleModel4 != null) {
                                        c39232Ik2.A00.setVisibility(8);
                                        c39232Ik2.A01.setVisibility(8);
                                        c39232Ik2.A04.setPadding(0, 0, 0, dimension);
                                    }
                                }
                            }
                        }
                        z2 = false;
                        if (zIsEmpty) {
                            c39232Ik2.A03.setVisibility(0);
                            CommerceBubbleModel commerceBubbleModel72 = c39232Ik2.A07.A01;
                            if (commerceBubbleModel72 == null) {
                            }
                            i2 = 0;
                            while (true) {
                                immutableList = c39232Ik2.A0H;
                                if (i2 < immutableList.size()) {
                                }
                                i2++;
                            }
                            commerceBubbleModel2 = c39232Ik2.A07.A01;
                            if (commerceBubbleModel2 != null) {
                                c39232Ik2.A0D.setVisibility(8);
                                J39 j39222 = c39232Ik2.A07;
                                CommerceBubbleModel commerceBubbleModel822 = j39222.A01;
                                if (commerceBubbleModel822 == null) {
                                }
                            }
                        }
                    } else {
                        Integer numBLW2 = commerceBubbleModel.BLW();
                        if (numBLW2 == num) {
                            receipt2 = (Receipt) commerceBubbleModel;
                        } else {
                            if (numBLW2 != C0RG.A0C || (receipt2 = ((ReceiptCancellation) commerceBubbleModel).A01) == null) {
                            }
                            ImmutableList immutableList22 = c39232Ik2.A0H;
                            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) ((View) immutableList22.get(0)).getLayoutParams();
                            Resources resources3 = c39232Ik2.getResources();
                            int dimension22 = (int) resources3.getDimension(C01882._name_removed__res_0x7f19001b);
                            zIsEmpty = TextUtils.isEmpty(string);
                            BetterTextView betterTextView7 = c39232Ik2.A0E;
                            if (zIsEmpty) {
                            }
                            ((View) immutableList22.get(0)).setLayoutParams(marginLayoutParams3);
                            C43961wV c43961wV2 = c39232Ik2.A08;
                            CommerceBubbleModel commerceBubbleModel62 = j39.A01;
                            if (commerceBubbleModel62 == null) {
                                Preconditions.checkNotNull(c43961wV2);
                                if (TextUtils.isEmpty(str2)) {
                                }
                                z2 = false;
                                if (zIsEmpty) {
                                }
                            }
                        }
                        logoImage = receipt2.A04;
                        ImmutableList immutableList222 = c39232Ik2.A0H;
                        ViewGroup.MarginLayoutParams marginLayoutParams32 = (ViewGroup.MarginLayoutParams) ((View) immutableList222.get(0)).getLayoutParams();
                        Resources resources32 = c39232Ik2.getResources();
                        int dimension222 = (int) resources32.getDimension(C01882._name_removed__res_0x7f19001b);
                        zIsEmpty = TextUtils.isEmpty(string);
                        BetterTextView betterTextView72 = c39232Ik2.A0E;
                        if (zIsEmpty) {
                        }
                        ((View) immutableList222.get(0)).setLayoutParams(marginLayoutParams32);
                        C43961wV c43961wV22 = c39232Ik2.A08;
                        CommerceBubbleModel commerceBubbleModel622 = j39.A01;
                        if (commerceBubbleModel622 == null) {
                        }
                    }
                }
                string = context.getString(i);
                commerceBubbleModel = j39.A01;
                if (commerceBubbleModel == null) {
                }
            }
            Context context2 = c39232Ik2.getContext();
            if (commerceBubbleModel5 == null) {
                str = null;
            } else {
                Integer numBLW3 = commerceBubbleModel5.BLW();
                if (numBLW3 == C0RG.A01) {
                    receipt = (Receipt) commerceBubbleModel5;
                } else {
                    receipt = ((ReceiptCancellation) commerceBubbleModel5).A01;
                    if (receipt == null || numBLW3 != C0RG.A0C) {
                    }
                }
                str = receipt.A0E;
            }
            Intent intentA02 = IY9.A02(context2, str);
            Preconditions.checkNotNull(intentA02);
            c39232Ik2.setOnClickListener(new ViewOnClickListenerC42236Jzt(0, intentA02, commerceDataA00, this));
        }
    }
}
