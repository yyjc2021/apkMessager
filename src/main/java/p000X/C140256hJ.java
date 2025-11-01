package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.maps.FbMapViewDelegate;
import com.facebook.messaging.business.attachments.generic.model.LogoImage;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.commerce.model.retail.CommerceBubbleModel;
import com.facebook.messaging.business.commerce.model.retail.CommerceData;
import com.facebook.messaging.business.commerce.model.retail.Shipment;
import com.facebook.messaging.business.commerce.model.retail.ShipmentTrackingEvent;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.6hJ */
/* loaded from: classes4.dex */
public final class C140256hJ extends AEU {
    public Context A00;
    public C40898JXb A01;
    public C06I A02;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        Context context = this.A00;
        C39233Ik3 c39233Ik3 = new C39233Ik3(context, null, 0);
        c39233Ik3.A02 = C271818c.A00(3);
        c39233Ik3.A07 = (C41674JlY) AbstractC272018e.A05(115130);
        c39233Ik3.A08 = (C40890JWt) AbstractC272018e.A07(context, 115521);
        C7Pp c7Pp = new C7Pp();
        Preconditions.checkNotNull(context);
        c7Pp.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39233Ik3.A09 = c7Pp;
        c39233Ik3.A0D(C01932._name_removed__res_0x7f1e056b);
        c39233Ik3.A00 = (ViewStub) AbstractC07540Bh.A02(c39233Ik3, R.id._name_removed__res_0x7f0b04b8);
        c39233Ik3.A01 = (FbDraweeView) AbstractC07540Bh.A02(c39233Ik3, R.id._name_removed__res_0x7f0b04b5);
        c39233Ik3.A0C = AbstractC93764aE.A0P(c39233Ik3, R.id._name_removed__res_0x7f0b04ef);
        c39233Ik3.A0D = AbstractC93764aE.A0P(c39233Ik3, R.id._name_removed__res_0x7f0b04fb);
        c39233Ik3.A0F = AbstractC93764aE.A0P(c39233Ik3, R.id._name_removed__res_0x7f0b04fa);
        c39233Ik3.A0E = AbstractC93764aE.A0P(c39233Ik3, R.id._name_removed__res_0x7f0b04fd);
        c39233Ik3.A0G = AbstractC93764aE.A0P(c39233Ik3, R.id._name_removed__res_0x7f0b04fc);
        c39233Ik3.A0A = AbstractC93764aE.A0P(c39233Ik3, R.id._name_removed__res_0x7f0b04f7);
        c39233Ik3.A0H = ImmutableList.m413of((Object) AbstractC07540Bh.A02(c39233Ik3, R.id._name_removed__res_0x7f0b04f1), (Object) AbstractC07540Bh.A02(c39233Ik3, R.id._name_removed__res_0x7f0b04f2), (Object) AbstractC07540Bh.A02(c39233Ik3, R.id._name_removed__res_0x7f0b04f3));
        c39233Ik3.A0B = AbstractC93764aE.A0P(c39233Ik3, R.id._name_removed__res_0x7f0b04f9);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C7LL c7ll = new C7LL(c39233Ik3);
        c7ll.A00 = c39233Ik3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7ll;
    }

    /* JADX WARN: Code restructure failed: missing block: B:291:0x0294, code lost:
    
        if (r3 == p000X.C0RG.A1O) goto L292;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x020b A[PHI: r6
      0x020b: PHI (r6v10 android.view.View) = (r6v26 android.view.View), (r6v27 android.view.View) binds: [B:254:0x01ce, B:259:0x0200] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x02be A[EDGE_INSN: B:322:0x02be->B:301:0x02be BREAK  A[LOOP:0: B:248:0x01b4->B:261:0x0208], SYNTHETIC] */
    @Override // p000X.AEU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) throws Resources.NotFoundException {
        LogoImage logoImage;
        CommerceBubbleModel commerceBubbleModel;
        String string;
        CommerceBubbleModel commerceBubbleModel2;
        String strA0l;
        boolean zIsEmpty;
        CommerceBubbleModel commerceBubbleModel3;
        String string2;
        CommerceBubbleModel commerceBubbleModel4;
        String str;
        int i;
        ImmutableList immutableList;
        int size;
        ImmutableList immutableList2;
        int size2;
        ImmutableList immutableList3;
        int size3;
        Resources resources;
        int i2;
        Resources resources2;
        int i3;
        Shipment shipment;
        Preconditions.checkNotNull(interfaceC22304AjR);
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        Preconditions.checkNotNull(c118265hNBG0);
        I8V i8vBHs = c118265hNBG0.BHs();
        Preconditions.checkNotNull(i8vBHs);
        C39233Ik3 c39233Ik3 = ((C7LL) jo0).A00;
        I8V i8vA02 = I8V.A02(i8vBHs);
        if (i8vA02 != null) {
            CommerceData commerceDataA00 = JDS.A00(i8vA02);
            Preconditions.checkNotNull(commerceDataA00);
            CommerceBubbleModel commerceBubbleModel5 = commerceDataA00.A00;
            if (commerceBubbleModel5 != null) {
                C7Pp c7Pp = c39233Ik3.A09;
                Preconditions.checkState(AbstractC41091Jc0.A01(commerceBubbleModel5.BLW()));
                c7Pp.A01 = commerceBubbleModel5;
                if (c39233Ik3.A03 == null) {
                    ViewStub viewStub = c39233Ik3.A00;
                    viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e055f);
                    FbMapViewDelegate fbMapViewDelegate = (FbMapViewDelegate) viewStub.inflate();
                    c39233Ik3.A03 = fbMapViewDelegate;
                    fbMapViewDelegate.A04(null);
                    Context context = c39233Ik3.getContext();
                    CommerceBubbleModel commerceBubbleModel6 = c39233Ik3.A09.A01;
                    CommerceData commerceData = new CommerceData();
                    commerceData.A00 = commerceBubbleModel6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Intent intentA02 = IY8.A02(context, commerceData);
                    c39233Ik3.A04 = new C42512KAk(intentA02, c39233Ik3);
                    c39233Ik3.A05 = new C42514KAm(intentA02, c39233Ik3);
                    c39233Ik3.A06 = new C42518KAq(c39233Ik3);
                }
                c39233Ik3.A08.A01(c39233Ik3.A03, c39233Ik3.A09.A01);
                InterfaceC55675Rmc interfaceC55675Rmc = c39233Ik3.A06;
                if (interfaceC55675Rmc != null) {
                    c39233Ik3.A03.A06(interfaceC55675Rmc);
                }
                C41674JlY c41674JlY = c39233Ik3.A07;
                FbDraweeView fbDraweeView = c39233Ik3.A01;
                CommerceBubbleModel commerceBubbleModel7 = c39233Ik3.A09.A01;
                if (commerceBubbleModel7 == null) {
                    logoImage = null;
                    CallerContext callerContext = C39233Ik3.A0I;
                    c41674JlY.A01(callerContext, fbDraweeView, logoImage);
                    C7Pp c7Pp2 = c39233Ik3.A09;
                    commerceBubbleModel = c7Pp2.A01;
                    if (commerceBubbleModel == null) {
                        string = null;
                        CommerceBubbleModel commerceBubbleModel8 = c7Pp2.A01;
                        String string3 = (commerceBubbleModel8 == null && commerceBubbleModel8.BLW() == C0RG.A15) ? c7Pp2.A00.getResources().getString(2132020253) : null;
                        commerceBubbleModel2 = c7Pp2.A01;
                        if (commerceBubbleModel2 == null) {
                            strA0l = null;
                            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(strA0l)) {
                                c39233Ik3.A0D.setVisibility(8);
                                c39233Ik3.A0F.setVisibility(8);
                            } else {
                                BetterTextView betterTextView = c39233Ik3.A0D;
                                betterTextView.setVisibility(0);
                                BetterTextView betterTextView2 = c39233Ik3.A0F;
                                betterTextView2.setVisibility(0);
                                betterTextView.setText(string);
                                betterTextView2.setText(strA0l);
                            }
                            zIsEmpty = TextUtils.isEmpty(string3);
                            BetterTextView betterTextView3 = c39233Ik3.A0C;
                            if (zIsEmpty) {
                                betterTextView3.setVisibility(0);
                                betterTextView3.setText(string3);
                            } else {
                                betterTextView3.setVisibility(8);
                            }
                            commerceBubbleModel3 = c7Pp2.A01;
                            if (commerceBubbleModel3 == null) {
                                string2 = null;
                                commerceBubbleModel4 = c7Pp2.A01;
                                if (commerceBubbleModel4 == null) {
                                    str = null;
                                    if (!TextUtils.isEmpty(string2) || TextUtils.isEmpty(str)) {
                                        c39233Ik3.A0E.setVisibility(8);
                                        c39233Ik3.A0G.setVisibility(8);
                                    } else {
                                        BetterTextView betterTextView4 = c39233Ik3.A0E;
                                        betterTextView4.setVisibility(0);
                                        BetterTextView betterTextView5 = c39233Ik3.A0G;
                                        betterTextView5.setVisibility(0);
                                        betterTextView4.setText(string2);
                                        betterTextView5.setText(str);
                                    }
                                    CommerceBubbleModel commerceBubbleModel9 = c39233Ik3.A09.A01;
                                    ImmutableList immutableListAum = commerceBubbleModel9 == null ? commerceBubbleModel9.Aum() : ImmutableList.m410of();
                                    c39233Ik3.A0A.setText(immutableListAum.size() == 1 ? 2132020262 : 2132020263);
                                    i = 0;
                                    while (true) {
                                        immutableList = c39233Ik3.A0H;
                                        if (i < immutableList.size()) {
                                            break;
                                        }
                                        PlatformGenericAttachmentItem platformGenericAttachmentItem = i < immutableListAum.size() ? (PlatformGenericAttachmentItem) immutableListAum.get(i) : null;
                                        View view = (View) immutableList.get(i);
                                        View view2 = view;
                                        if (platformGenericAttachmentItem != null) {
                                            view.setVisibility(0);
                                            FbDraweeView fbDraweeView2 = (FbDraweeView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b04f4);
                                            Uri uri = platformGenericAttachmentItem.A03;
                                            if (uri != null) {
                                                fbDraweeView2.A08(uri, callerContext);
                                            }
                                            ((TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b04f6)).setText(platformGenericAttachmentItem.A0G);
                                            TextView textView = (TextView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b04f5);
                                            String str2 = platformGenericAttachmentItem.A0B;
                                            view2 = textView;
                                            if (TextUtils.isEmpty(str2)) {
                                                view2.setVisibility(8);
                                            } else {
                                                textView.setVisibility(0);
                                                textView.setText(str2);
                                            }
                                        }
                                        i++;
                                    }
                                    CommerceBubbleModel commerceBubbleModel10 = c39233Ik3.A09.A01;
                                    ImmutableList immutableListAum2 = commerceBubbleModel10 == null ? commerceBubbleModel10.Aum() : ImmutableList.m410of();
                                    size = immutableListAum2.size();
                                    immutableList2 = c39233Ik3.A0H;
                                    if (size <= immutableList2.size()) {
                                        BetterTextView betterTextView6 = c39233Ik3.A0B;
                                        betterTextView6.setVisibility(0);
                                        betterTextView6.setText(StringLocaleUtil.A00(c39233Ik3.getResources().getString(2132020266), AnonymousClass001.A1Z(immutableListAum2.size() - immutableList2.size())));
                                    } else {
                                        c39233Ik3.A0B.setVisibility(8);
                                    }
                                    CommerceBubbleModel commerceBubbleModel11 = c39233Ik3.A09.A01;
                                    ImmutableList immutableListAum3 = commerceBubbleModel11 == null ? commerceBubbleModel11.Aum() : ImmutableList.m410of();
                                    Resources resources3 = c39233Ik3.getResources();
                                    int dimension = (int) resources3.getDimension(C01882._name_removed__res_0x7f19001b);
                                    int dimension2 = (int) resources3.getDimension(C01882._name_removed__res_0x7f190004);
                                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                    size2 = immutableListAum3.size();
                                    immutableList3 = c39233Ik3.A0H;
                                    if (size2 <= immutableList3.size()) {
                                        layoutParams.setMargins(dimension, dimension2, dimension, 0);
                                        size3 = immutableList3.size();
                                    } else if (!immutableListAum3.isEmpty()) {
                                        layoutParams.setMargins(dimension, dimension2, dimension, dimension);
                                        size3 = immutableListAum3.size();
                                    }
                                    ((View) immutableList3.get(size3 - 1)).setLayoutParams(layoutParams);
                                } else {
                                    Integer numBLW = commerceBubbleModel4.BLW();
                                    if (numBLW == C0RG.A0N) {
                                        str = ((Shipment) commerceBubbleModel4).A0C;
                                    } else if (numBLW == C0RG.A1O) {
                                        str = ((Shipment) commerceBubbleModel4).A07.A03;
                                    }
                                    if (TextUtils.isEmpty(string2)) {
                                        c39233Ik3.A0E.setVisibility(8);
                                        c39233Ik3.A0G.setVisibility(8);
                                        CommerceBubbleModel commerceBubbleModel92 = c39233Ik3.A09.A01;
                                        if (commerceBubbleModel92 == null) {
                                        }
                                        c39233Ik3.A0A.setText(immutableListAum.size() == 1 ? 2132020262 : 2132020263);
                                        i = 0;
                                        while (true) {
                                            immutableList = c39233Ik3.A0H;
                                            if (i < immutableList.size()) {
                                            }
                                            i++;
                                        }
                                        CommerceBubbleModel commerceBubbleModel102 = c39233Ik3.A09.A01;
                                        if (commerceBubbleModel102 == null) {
                                        }
                                        size = immutableListAum2.size();
                                        immutableList2 = c39233Ik3.A0H;
                                        if (size <= immutableList2.size()) {
                                        }
                                        CommerceBubbleModel commerceBubbleModel112 = c39233Ik3.A09.A01;
                                        if (commerceBubbleModel112 == null) {
                                        }
                                        Resources resources32 = c39233Ik3.getResources();
                                        int dimension3 = (int) resources32.getDimension(C01882._name_removed__res_0x7f19001b);
                                        int dimension22 = (int) resources32.getDimension(C01882._name_removed__res_0x7f190004);
                                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                                        size2 = immutableListAum3.size();
                                        immutableList3 = c39233Ik3.A0H;
                                        if (size2 <= immutableList3.size()) {
                                        }
                                        ((View) immutableList3.get(size3 - 1)).setLayoutParams(layoutParams2);
                                    }
                                }
                            } else {
                                if (commerceBubbleModel3.BLW() != C0RG.A0N || TextUtils.isEmpty(((Shipment) commerceBubbleModel3).A0C)) {
                                    if (c7Pp2.A01.BLW() == C0RG.A1O) {
                                        resources = c7Pp2.A00.getResources();
                                        i2 = 2132020258;
                                    }
                                    string2 = null;
                                    commerceBubbleModel4 = c7Pp2.A01;
                                    if (commerceBubbleModel4 == null) {
                                    }
                                } else {
                                    resources = c7Pp2.A00.getResources();
                                    i2 = 2132020261;
                                }
                                string2 = resources.getString(i2);
                                commerceBubbleModel4 = c7Pp2.A01;
                                if (commerceBubbleModel4 == null) {
                                }
                            }
                        } else {
                            Integer numBLW2 = commerceBubbleModel2.BLW();
                            if (numBLW2 == C0RG.A0N) {
                                strA0l = ((Shipment) commerceBubbleModel2).A0D;
                                if (TextUtils.isEmpty(string)) {
                                    c39233Ik3.A0D.setVisibility(8);
                                    c39233Ik3.A0F.setVisibility(8);
                                    zIsEmpty = TextUtils.isEmpty(string3);
                                    BetterTextView betterTextView32 = c39233Ik3.A0C;
                                    if (zIsEmpty) {
                                    }
                                    commerceBubbleModel3 = c7Pp2.A01;
                                    if (commerceBubbleModel3 == null) {
                                    }
                                }
                            } else {
                                if (numBLW2 == C0RG.A02 || numBLW2 == C0RG.A0Y || numBLW2 == C0RG.A0j || numBLW2 == C0RG.A0u || numBLW2 == C0RG.A1G) {
                                    strA0l = ((ShipmentTrackingEvent) commerceBubbleModel2).A05;
                                } else if (numBLW2 == C0RG.A15) {
                                    strA0l = AbstractC93744aC.A0l(c7Pp2.A00.getResources(), ((ShipmentTrackingEvent) c7Pp2.A01).A05, 2132020252);
                                } else if (numBLW2 == C0RG.A1O) {
                                }
                                if (TextUtils.isEmpty(string)) {
                                }
                            }
                        }
                    } else {
                        Integer numBLW3 = commerceBubbleModel.BLW();
                        if (numBLW3 == C0RG.A0N) {
                            resources2 = c7Pp2.A00.getResources();
                            i3 = 2132020265;
                            string = resources2.getString(i3);
                            CommerceBubbleModel commerceBubbleModel82 = c7Pp2.A01;
                            if (commerceBubbleModel82 == null) {
                                commerceBubbleModel2 = c7Pp2.A01;
                                if (commerceBubbleModel2 == null) {
                                }
                            }
                        } else if (numBLW3 == C0RG.A02 || numBLW3 == C0RG.A0Y) {
                            resources2 = c7Pp2.A00.getResources();
                            i3 = 2132020261;
                            string = resources2.getString(i3);
                            CommerceBubbleModel commerceBubbleModel822 = c7Pp2.A01;
                            if (commerceBubbleModel822 == null) {
                            }
                        } else {
                            if (numBLW3 == C0RG.A0j) {
                                resources2 = c7Pp2.A00.getResources();
                                i3 = 2132020259;
                            } else if (numBLW3 == C0RG.A0u) {
                                resources2 = c7Pp2.A00.getResources();
                                i3 = 2132020264;
                            } else if (numBLW3 == C0RG.A1G) {
                                resources2 = c7Pp2.A00.getResources();
                                i3 = 2132020260;
                            } else {
                                if (numBLW3 != C0RG.A15) {
                                }
                                resources2 = c7Pp2.A00.getResources();
                                i3 = 2132020261;
                            }
                            string = resources2.getString(i3);
                            CommerceBubbleModel commerceBubbleModel8222 = c7Pp2.A01;
                            if (commerceBubbleModel8222 == null) {
                            }
                        }
                    }
                } else {
                    if (commerceBubbleModel7 instanceof Shipment) {
                        shipment = (Shipment) commerceBubbleModel7;
                    } else {
                        if (!(commerceBubbleModel7 instanceof ShipmentTrackingEvent) || (shipment = ((ShipmentTrackingEvent) commerceBubbleModel7).A02) == null) {
                        }
                        CallerContext callerContext2 = C39233Ik3.A0I;
                        c41674JlY.A01(callerContext2, fbDraweeView, logoImage);
                        C7Pp c7Pp22 = c39233Ik3.A09;
                        commerceBubbleModel = c7Pp22.A01;
                        if (commerceBubbleModel == null) {
                        }
                    }
                    logoImage = shipment.A04;
                    CallerContext callerContext22 = C39233Ik3.A0I;
                    c41674JlY.A01(callerContext22, fbDraweeView, logoImage);
                    C7Pp c7Pp222 = c39233Ik3.A09;
                    commerceBubbleModel = c7Pp222.A01;
                    if (commerceBubbleModel == null) {
                    }
                }
            }
            Intent intentA022 = IY8.A02(c39233Ik3.getContext(), commerceDataA00);
            Preconditions.checkNotNull(intentA022);
            c39233Ik3.setOnClickListener(new ViewOnClickListenerC42236Jzt(1, intentA022, commerceDataA00, this));
        }
    }
}
