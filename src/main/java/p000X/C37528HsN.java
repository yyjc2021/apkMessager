package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.messaging.montage.composer.art.view.ArtItemView;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsN */
/* loaded from: classes8.dex */
public final class C37528HsN extends C4K7 implements CallerContextable {
    public static final String __redex_internal_original_name = "BottomSheetRecentAdapter";
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public JN5 A06;
    public ArrayList A07;
    public Map A08;

    public static final void A00(C44C c44c, C40763JRi c40763JRi) {
        Uri uri = c40763JRi.A00;
        View view = c44c.A0I;
        C24750yX.A0K(view, ECE.A00(0));
        if (uri == null) {
            AbstractC1286864n.A06(view, C5LL.A02, CallerContext.A06(C37528HsN.class));
            return;
        }
        CallerContext callerContextA06 = CallerContext.A06(C37528HsN.class);
        C24750yX.A0G(view, 2);
        AbstractC1286864n.A06(view, AbstractC36436HSr.A0T(uri), callerContextA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(FbUserSession fbUserSession, C41896JrH c41896JrH, C37528HsN c37528HsN) {
        String strA00;
        StringBuilder sbA0k;
        ArtItem artItem;
        String str;
        ArtItem artItem2;
        String str2;
        EnumC39878IwN enumC39878IwN;
        ArrayList arrayList = c37528HsN.A07;
        int iIndexOf = arrayList.indexOf(c41896JrH);
        if (iIndexOf != -1) {
            arrayList.remove(iIndexOf);
        }
        arrayList.add(0, c41896JrH);
        if (arrayList.size() > 20) {
            arrayList.remove(20);
        }
        C2Vc c2Vc = (C2Vc) C1C7.A05(fbUserSession, 66676);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        ArrayList arrayList2 = c37528HsN.A07;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            C41896JrH c41896JrH2 = (C41896JrH) arrayList2.get(i);
            if (c41896JrH2 != null) {
                strA00 = "";
                switch (c41896JrH2.A02.intValue()) {
                    case 0:
                        Emoji emoji = c41896JrH2.A01;
                        if (emoji != null) {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("e:");
                            strA00 = emoji.A00();
                            strA00 = AnonymousClass001.A0e(strA00, sbA0k);
                            break;
                        }
                        break;
                    case 1:
                        artItem = c41896JrH2.A00;
                        if (artItem != null) {
                            sbA0k = AnonymousClass001.A0k();
                            str = "ms:";
                            sbA0k.append(str);
                            strA00 = artItem.A09;
                            strA00 = AnonymousClass001.A0e(strA00, sbA0k);
                            break;
                        }
                        break;
                    case 2:
                        artItem2 = c41896JrH2.A00;
                        if (artItem2 != null) {
                            sbA0k = AnonymousClass001.A0k();
                            str2 = "ss:";
                            sbA0k.append(str2);
                            enumC39878IwN = artItem2.A03;
                            if (enumC39878IwN != EnumC39878IwN.LOCATION) {
                                strA00 = OG9.__redex_internal_original_name;
                            } else if (enumC39878IwN == EnumC39878IwN.TIME) {
                                strA00 = "t";
                            } else if (enumC39878IwN == EnumC39878IwN.DATE) {
                                strA00 = "d";
                            } else if (enumC39878IwN == EnumC39878IwN.BATTERY) {
                                strA00 = "b";
                            }
                            strA00 = AnonymousClass001.A0e(strA00, sbA0k);
                            break;
                        }
                        break;
                    case 3:
                        artItem = c41896JrH2.A00;
                        if (artItem != null) {
                            sbA0k = AnonymousClass001.A0k();
                            str = "s:";
                            sbA0k.append(str);
                            strA00 = artItem.A09;
                            strA00 = AnonymousClass001.A0e(strA00, sbA0k);
                            break;
                        }
                        break;
                    case 4:
                        ArtItem artItem3 = c41896JrH2.A00;
                        if (artItem3 != null) {
                            sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("is:");
                            EnumC39884IwT enumC39884IwT = artItem3.A01;
                            if (enumC39884IwT == EnumC39884IwT.POLL) {
                                strA00 = MDo.__redex_internal_original_name;
                            } else if (enumC39884IwT == EnumC39884IwT.MENTION) {
                                strA00 = "m";
                            }
                            strA00 = AnonymousClass001.A0e(strA00, sbA0k);
                            break;
                        }
                        break;
                    default:
                        artItem2 = c41896JrH2.A00;
                        if (artItem2 != null) {
                            sbA0k = AnonymousClass001.A0k();
                            str2 = "ssi:";
                            sbA0k.append(str2);
                            enumC39878IwN = artItem2.A03;
                            if (enumC39878IwN != EnumC39878IwN.LOCATION) {
                            }
                            strA00 = AnonymousClass001.A0e(strA00, sbA0k);
                            break;
                        }
                        break;
                }
            } else {
                strA00 = null;
            }
            sbA0k2.append(strA00);
            if (i < ECF.A06(arrayList2)) {
                sbA0k2.append(',');
            }
        }
        c2Vc.A03("messenger_camera_recent_art_v1", C24750yX.A03(sbA0k2));
        c37528HsN.A07();
    }

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        Emoji emoji;
        C40763JRi c40763JRi;
        ArtItem artItem;
        ArtItem artItem2;
        ArtItem artItem3;
        ArtItem artItem4;
        C24750yX.A0G(c44c, 0);
        int itemViewType = getItemViewType(i);
        String str = null;
        if (itemViewType == 0) {
            C41896JrH c41896JrH = (C41896JrH) this.A07.get(i);
            if (c41896JrH == null || (emoji = c41896JrH.A01) == null) {
                return;
            }
            ((AbstractC37596HtV) c44c).A0A(emoji);
            return;
        }
        if (itemViewType == 1) {
            C41896JrH c41896JrH2 = (C41896JrH) this.A07.get(i);
            if (c41896JrH2 != null && (artItem = c41896JrH2.A00) != null) {
                str = artItem.A09;
            }
            ArtItem artItem5 = (ArtItem) this.A08.get(str);
            if (artItem5 != null && (c40763JRi = artItem5.A02) != null && c40763JRi.A00 != null && c40763JRi.A01 != null) {
                A00(c44c, c40763JRi);
                ((C37598HtX) c44c).A00 = artItem5;
                return;
            }
            ((C42360K4o) C273418w.A0D(this.A05)).A00 = new C37827HyM(c44c, this, i);
            if (str != null) {
                C42360K4o c42360K4o = (C42360K4o) C273418w.A0D(this.A05);
                J2A j2a = new J2A();
                j2a.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c42360K4o.A00 == null) {
                    throw AnonymousClass001.A0O();
                }
                C64352vo c64352voA00 = C64352vo.A00(60);
                c64352voA00.A08("montageStickerId", j2a.A00);
                C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
                long j = AbstractC36548HYb.A0A;
                c84793wtA00.A0C(j);
                c84793wtA00.A0B(j);
                ((AbstractC91064Mx) c84793wtA00).A01 = 2;
                SettableFuture settableFutureA06 = ((C1OB) AbstractC29061Hl.A06(c42360K4o.A02, 16586)).A06(c84793wtA00);
                c42360K4o.A01 = settableFutureA06;
                C273418w.A0J(c42360K4o.A03, new C30615EWh(j2a, c42360K4o), settableFutureA06);
                return;
            }
            return;
        }
        if (itemViewType == 2) {
            View view = c44c.A0I;
            C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.view.ArtItemView");
            ArtItemView artItemView = (ArtItemView) view;
            C41896JrH c41896JrH3 = (C41896JrH) this.A07.get(i);
            if (c41896JrH3 == null || (artItem2 = c41896JrH3.A00) == null || artItem2.A03 == null) {
                return;
            }
            ((C37598HtX) c44c).A00 = artItem2;
            Context context = this.A00;
            C24750yX.A0B(context);
            artItemView.A0U(C1BN.A08(AbstractC272018e.A07(context, 65552)), artItem2, C0RG.A01);
            return;
        }
        if (itemViewType == 4) {
            View view2 = c44c.A0I;
            C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.interactivesticker.InteractiveStickerItemView");
            IYu iYu = (IYu) view2;
            C41896JrH c41896JrH4 = (C41896JrH) this.A07.get(i);
            if (c41896JrH4 == null || (artItem3 = c41896JrH4.A00) == null || artItem3.A01 == null) {
                return;
            }
            ((C37598HtX) c44c).A00 = artItem3;
            iYu.A0G(AbstractC165617oR.A0D(this.A04), artItem3);
            return;
        }
        if (itemViewType == 5) {
            View view3 = c44c.A0I;
            C24750yX.A0K(view3, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.interactivesticker.SmartStickerIconItemView");
            IYv iYv = (IYv) view3;
            C41896JrH c41896JrH5 = (C41896JrH) this.A07.get(i);
            if (c41896JrH5 == null || (artItem4 = c41896JrH5.A00) == null || artItem4.A03 == null) {
                return;
            }
            ((C37598HtX) c44c).A00 = artItem4;
            iYv.A0G(AbstractC165617oR.A0D(this.A04), artItem4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.IjL, android.view.View] */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        ArtItemView artItemView;
        ?? iYu;
        C24750yX.A0G(viewGroup, 0);
        Context context = this.A00;
        int width = ((viewGroup.getWidth() - (context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e) * 3)) - (context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190014) * 2)) / 4;
        if (i == 0) {
            AbstractC37596HtV abstractC37596HtVByo = ((InterfaceC44270Ktr) C273418w.A0D(this.A01)).Byo(viewGroup);
            View view = abstractC37596HtVByo.A0I;
            AbstractC36440HSv.A0y(view, -1, width);
            view.setScaleX(1.4f);
            view.setScaleY(1.4f);
            view.setOnClickListener(new ViewOnClickListenerC42224Jzh(this, AbstractC93734aB.A1C(abstractC37596HtVByo)));
            return abstractC37596HtVByo;
        }
        if (i == 1) {
            ImageView imageView = new ImageView(viewGroup.getContext());
            String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132027324);
            AbstractC36440HSv.A0y(imageView, -1, width);
            imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            C37598HtX c37598HtX = new C37598HtX(imageView, this);
            imageView.setOnClickListener(new ViewOnClickListenerC42225Jzi(this, AbstractC93734aB.A1C(c37598HtX)));
            imageView.setContentDescription(strA0k);
            return c37598HtX;
        }
        if (i != 2) {
            if (i == 4) {
                iYu = new IYu(AbstractC93734aB.A0B(viewGroup));
            } else {
                if (i != 5) {
                    C273418w.A06(this.A03).DBI(__redex_internal_original_name, StringLocaleUtil.A00("Invalid viewtype %d", AnonymousClass001.A1Z(i)));
                    ImageView imageView2 = new ImageView(viewGroup.getContext());
                    AbstractC36440HSv.A0y(imageView2, -1, width);
                    imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    return new C37598HtX(imageView2, this);
                }
                iYu = new IYv(AbstractC93734aB.A0B(viewGroup));
            }
            iYu.setScale(1.0f);
            AbstractC36440HSv.A0y(iYu, -1, width);
            artItemView = iYu;
        } else {
            ArtItemView artItemView2 = new ArtItemView(AbstractC93734aB.A0B(viewGroup));
            AbstractC36440HSv.A0y(artItemView2, -1, width);
            artItemView2.setBackgroundResource(0);
            artItemView = artItemView2;
        }
        C37598HtX c37598HtX2 = new C37598HtX(artItemView, this);
        artItemView.setOnClickListener(new ViewOnClickListenerC42225Jzi(this, AbstractC93734aB.A1C(c37598HtX2)));
        return c37598HtX2;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A07.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        C41896JrH c41896JrH;
        ArrayList arrayList = this.A07;
        if (arrayList.get(i) == null || (c41896JrH = (C41896JrH) arrayList.get(i)) == null) {
            return -1;
        }
        switch (c41896JrH.A02.intValue()) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            default:
                return 5;
        }
    }
}
