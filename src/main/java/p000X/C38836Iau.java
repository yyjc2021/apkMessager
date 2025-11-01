package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.professionalservices.booking.p058ui.BookingAttachmentLinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomRelativeLayout;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Iterator;
import java.util.TimeZone;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iau, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38836Iau extends AEU {
    public Context A00;
    public InterfaceC76673fl A01;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x07c5  */
    @Override // p000X.AEU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A01(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) throws Resources.NotFoundException {
        I8V i8vBHs;
        I8K i8kA0w;
        BetterTextView betterTextViewA00;
        int i;
        BetterTextView betterTextViewA002;
        int i2;
        BetterTextView betterTextViewA003;
        View.OnClickListener k0a;
        EnumC39978Ixz enumC39978Ixz;
        int iOrdinal;
        C38018I4l c38018I4lB4G;
        TreeJNI treeJNIA0L;
        int i3;
        ImmutableList immutableListA1I;
        HT4 ht4A0V;
        String strA0v;
        int i4;
        ImmutableList immutableListA1I2;
        ImmutableList immutableListA1I3;
        String strA0m;
        Integer num;
        int i5;
        String strA02;
        ImmutableList immutableListA1I4;
        String strA0m2;
        ImmutableList immutableListA1I5;
        HT4 ht4A0J;
        String strA0t;
        C38842Ib0 c38842Ib0 = (C38842Ib0) jo0.A00;
        Message message = c181488gO.A03;
        c38842Ib0.A00 = C1CL.A02(fbUserSession);
        BookingAttachmentLinearLayout bookingAttachmentLinearLayout = (BookingAttachmentLinearLayout) AbstractC07540Bh.A02(c38842Ib0, R.id._name_removed__res_0x7f0b02ad);
        CustomRelativeLayout customRelativeLayout = (CustomRelativeLayout) AbstractC07540Bh.A02(c38842Ib0, R.id._name_removed__res_0x7f0b1228);
        K08.A00(bookingAttachmentLinearLayout, fbUserSession, message, c38842Ib0, 12);
        bookingAttachmentLinearLayout.A06 = new C40765JRk(fbUserSession, message, c38842Ib0);
        bookingAttachmentLinearLayout.removeViews(1, bookingAttachmentLinearLayout.getChildCount() - 1);
        C118265hN c118265hNBG0 = message.A09.BG0();
        if (c118265hNBG0 != null && (i8vBHs = c118265hNBG0.BHs()) != null && (i8kA0w = i8vBHs.A0w()) != null) {
            HT4 ht4 = (HT4) i8vBHs.A0U(C38018I4l.class, -2080170556);
            if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C58462jc.class, 1658771266, -1921453272)) != null && (strA0t = ht4A0J.A0t(-2076227591)) != null) {
                bookingAttachmentLinearLayout.A09 = TimeZone.getTimeZone(strA0t);
            }
            FbDraweeView fbDraweeView = (FbDraweeView) bookingAttachmentLinearLayout.A02.findViewById(R.id._name_removed__res_0x7f0b0132);
            TextView textView = (TextView) bookingAttachmentLinearLayout.A02.findViewById(R.id._name_removed__res_0x7f0b0134);
            TextView textView2 = (TextView) bookingAttachmentLinearLayout.A02.findViewById(R.id._name_removed__res_0x7f0b0133);
            HTL htl = bookingAttachmentLinearLayout.A03;
            Context context = bookingAttachmentLinearLayout.getContext();
            ImageBlockLayout imageBlockLayout = bookingAttachmentLinearLayout.A02;
            AbstractC272018e.A0F(htl);
            try {
                J7V j7v = new J7V();
                j7v.A00 = context;
                j7v.A01 = imageBlockLayout;
                j7v.A04 = fbDraweeView;
                j7v.A03 = textView;
                j7v.A02 = textView2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                EnumC198249Yf enumC198249Yf = EnumC198249Yf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                EnumC198249Yf enumC198249Yf2 = (EnumC198249Yf) i8vBHs.A0h(enumC198249Yf, -1084549419);
                if (enumC198249Yf2 != null) {
                    EnumC40011Iya enumC40011Iya = (EnumC40011Iya) i8kA0w.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136);
                    String strA0t2 = i8kA0w.A0t(-892481550);
                    String string = context.getResources().getString(2132024577);
                    if (enumC40011Iya != null && !TextUtils.isEmpty(strA0t2)) {
                        if (JEV.A00(i8kA0w)) {
                            num = enumC40011Iya == EnumC40011Iya.CONFIRMED ? C0RG.A01 : C0RG.A0Y;
                            i5 = C01903.professionalservices_appointment_reminder_header_icon;
                        } else {
                            bookingAttachmentLinearLayout.A02.setVisibility(0);
                            int iOrdinal2 = enumC198249Yf2.ordinal();
                            if (iOrdinal2 == 1) {
                                int iOrdinal3 = enumC40011Iya.ordinal();
                                if (iOrdinal3 == 5) {
                                    num = C0RG.A01;
                                    strA0t2 = context.getResources().getString(2132018656);
                                } else if (iOrdinal3 == 7) {
                                    num = C0RG.A00;
                                }
                                i5 = C01903.professionalservices_appointment_header_icon;
                            } else if (iOrdinal2 == 6) {
                                C58462jc c58462jcA0K = C18N.A0K(i8kA0w, -1442296241, 203395345);
                                if (c58462jcA0K == null || (immutableListA1I4 = c58462jcA0K.A1I()) == null || immutableListA1I4.isEmpty()) {
                                    strA02 = null;
                                } else {
                                    C38018I4l c38018I4lB4G2 = i8kA0w.B4G();
                                    if (c38018I4lB4G2 == null || (strA0m2 = c38018I4lB4G2.A0m()) == null) {
                                        strA02 = "";
                                    } else {
                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                        if (!immutableListA1I4.isEmpty()) {
                                            Iterator<E> it = immutableListA1I4.iterator();
                                            while (it.hasNext()) {
                                                arrayListA0t.add(KQE.A00(ECF.A0S(it).A1D(), strA0m2));
                                            }
                                        }
                                        strA02 = AbstractC41944JsD.A02(context, arrayListA0t);
                                    }
                                }
                                String string2 = context.getResources().getString(2132018694);
                                String str = string2;
                                if (AbstractC29281Ij.A0A(strA02)) {
                                    str = null;
                                    strA02 = string2;
                                }
                                Enum enumA0h = i8kA0w.A0h(EnumC39988IyD.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 576854523);
                                Integer num2 = C0RG.A0N;
                                switch (enumC40011Iya.ordinal()) {
                                    case 1:
                                    case 3:
                                        num2 = C0RG.A0Y;
                                        break;
                                    case 2:
                                        num2 = C0RG.A0C;
                                        break;
                                    case 5:
                                        num2 = C0RG.A01;
                                        break;
                                    case 7:
                                        num2 = C0RG.A00;
                                        break;
                                    case 9:
                                        if (enumA0h != null && enumA0h != EnumC39988IyD.INSTANT_BOOKING) {
                                            num2 = C0RG.A0j;
                                            break;
                                        }
                                        break;
                                }
                                j7v.A00(num2, strA02, str, C01903.professionalservices_appointment_header_icon);
                            } else if (iOrdinal2 == 7) {
                                long timeValue = i8kA0w.getTimeValue(-1573145462);
                                switch (enumC40011Iya.ordinal()) {
                                    case 1:
                                    case 3:
                                        num = C0RG.A0Y;
                                        i5 = C01903.professionalservices_appointment_header_icon;
                                        break;
                                    case 2:
                                        num = C0RG.A0C;
                                        i5 = C01903.professionalservices_appointment_header_icon;
                                        break;
                                    case 4:
                                    case 6:
                                    default:
                                        throw AnonymousClass001.A0L("Illegal booking status");
                                    case 5:
                                    case 7:
                                        break;
                                    case 8:
                                        if (AbstractC93734aB.A07(C18P.A0D(bookingAttachmentLinearLayout.A04)) <= timeValue) {
                                            if (!bookingAttachmentLinearLayout.A01.mIsPageContext) {
                                                j7v.A00(C0RG.A01, context.getString(2132018662), null, C01903.professionalservices_appointment_header_icon);
                                                break;
                                            } else {
                                                num = C0RG.A0N;
                                            }
                                        } else {
                                            num = C0RG.A0Y;
                                            strA0t2 = context.getString(2132018663);
                                        }
                                        i5 = C01903.professionalservices_appointment_header_icon;
                                        break;
                                }
                            } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
                                C58462jc c58462jcA0K2 = C18N.A0K(i8kA0w, -1442296241, 203395345);
                                if (c58462jcA0K2 != null && (immutableListA1I5 = c58462jcA0K2.A1I()) != null && !immutableListA1I5.isEmpty() && immutableListA1I5.get(0) != 0 && ((C58462jc) immutableListA1I5.get(0)).A1D() != null) {
                                    string = ((C58462jc) immutableListA1I5.get(0)).A1D().A0l();
                                }
                                num = C0RG.A0u;
                                i5 = C01903.professionalservices_appointment_header_icon;
                            }
                        }
                        j7v.A00(num, strA0t2, string, i5);
                    }
                }
                EnumC198249Yf enumC198249Yf3 = (EnumC198249Yf) i8vBHs.A0h(enumC198249Yf, -1084549419);
                if (enumC198249Yf3 != null) {
                    int iOrdinal4 = enumC198249Yf3.ordinal();
                    if (iOrdinal4 == 1) {
                        if (!bookingAttachmentLinearLayout.A01.mIsPageContext && EnumC40011Iya.PENDING == ((EnumC40011Iya) i8kA0w.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136))) {
                            C178148Ze.A00(bookingAttachmentLinearLayout.A07, "booking_consumer_pending_bubble_impression", i8kA0w.B4G().A0m(), null, i8kA0w.A0m());
                        }
                        Resources resources = bookingAttachmentLinearLayout.getResources();
                        int iA0J = AbstractC36435HSq.A0J(resources, 2132344837);
                        C58462jc c58462jcA0K3 = C18N.A0K(i8kA0w, -1442296241, 203395345);
                        if (c58462jcA0K3 != null && (immutableListA1I3 = c58462jcA0K3.A1I()) != null && !immutableListA1I3.isEmpty()) {
                            C38018I4l c38018I4lB4G3 = i8kA0w.B4G();
                            if (c38018I4lB4G3 == null || (strA0m = c38018I4lB4G3.A0m()) == null) {
                                strA0m = "";
                            }
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            if (!immutableListA1I3.isEmpty()) {
                                Iterator<E> it2 = immutableListA1I3.iterator();
                                while (it2.hasNext()) {
                                    arrayListA0t2.add(KQE.A00(ECF.A0S(it2).A1D(), strA0m));
                                }
                            }
                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                            IIG iigA05 = IVB.A05(c41681s6A0L);
                            iigA05.A01.A00 = fbUserSession;
                            iigA05.A02.set(0);
                            iigA05.A1r(AnonymousClass277.HORIZONTAL);
                            iigA05.A1r(AnonymousClass277.TOP);
                            IVB ivb = iigA05.A01;
                            ivb.A01 = arrayListA0t2;
                            BitSet bitSet = iigA05.A02;
                            bitSet.set(1);
                            ivb.A03 = true;
                            AbstractC88894Cm.A00(bitSet, iigA05.A03);
                            iigA05.A0D();
                            ComponentTree componentTreeA0O = AbstractC36440HSv.A0O(iigA05.A01, c41681s6A0L);
                            LithoView lithoView = new LithoView(c41681s6A0L);
                            lithoView.A12(componentTreeA0O);
                            bookingAttachmentLinearLayout.addView(lithoView);
                        }
                        TreeJNI treeJNIA0L2 = i8kA0w.A0L(-338933785, C58462jc.class, 2105074997);
                        if (treeJNIA0L2 != null) {
                            long timeValue2 = treeJNIA0L2.getTimeValue(109757538);
                            long timeValue3 = treeJNIA0L2.getTimeValue(100571);
                            Calendar calendar = Calendar.getInstance();
                            Calendar calendar2 = Calendar.getInstance();
                            calendar.setTimeInMillis(timeValue2 * 1000);
                            calendar2.setTimeInMillis(timeValue3 * 1000);
                            if (calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
                                int iA0J2 = AbstractC36435HSq.A0J(resources, 2132344837);
                                String string3 = context.getResources().getString(2132031041);
                                String strA01 = bookingAttachmentLinearLayout.A08.A01(bookingAttachmentLinearLayout.A09, i8kA0w.getTimeValue(-1573145462));
                                i3 = 1164250357;
                                String strA0t3 = i8kA0w.A0t(1164250357);
                                View viewA00 = BookingAttachmentLinearLayout.A00(bookingAttachmentLinearLayout, string3, strA01, strA0t3, C01903.fb_ic_calendar_24);
                                if (c58462jcA0K3 == null || (immutableListA1I2 = c58462jcA0K3.A1I()) == null || immutableListA1I2.isEmpty()) {
                                    AbstractC36438HSt.A1C(viewA00, viewA00.getPaddingLeft(), viewA00.getPaddingTop() + iA0J2);
                                }
                                String string4 = context.getResources().getString(2132031046);
                                long timeValue4 = treeJNIA0L2.getTimeValue(109757538);
                                long timeValue5 = treeJNIA0L2.getTimeValue(100571);
                                BookingAttachmentLinearLayout.A00(bookingAttachmentLinearLayout, string4, timeValue4 != timeValue5 ? bookingAttachmentLinearLayout.A08.A03(bookingAttachmentLinearLayout.A09, timeValue4, timeValue5) : bookingAttachmentLinearLayout.A08.A02(bookingAttachmentLinearLayout.A09, timeValue4), strA0t3, C01903.fb_ic_clock_24);
                            } else {
                                int iA0J3 = AbstractC36435HSq.A0J(resources, 2132344837);
                                i3 = 1164250357;
                                View viewA002 = BookingAttachmentLinearLayout.A00(bookingAttachmentLinearLayout, context.getResources().getString(2132030042), bookingAttachmentLinearLayout.A08.A00(bookingAttachmentLinearLayout.A09, i8kA0w.getTimeValue(-1573145462)), i8kA0w.A0t(1164250357), C01903.fb_ic_calendar_24);
                                if (c58462jcA0K3 == null || (immutableListA1I = c58462jcA0K3.A1I()) == null || immutableListA1I.isEmpty()) {
                                    AbstractC36438HSt.A1C(viewA002, viewA002.getPaddingLeft(), viewA002.getPaddingTop() + iA0J3);
                                }
                                String string5 = context.getResources().getString(2132030040);
                                String strA00 = treeJNIA0L2 != null ? bookingAttachmentLinearLayout.A08.A00(bookingAttachmentLinearLayout.A09, treeJNIA0L2.getTimeValue(100571)) : "";
                                View viewA0C = ECF.A0C(bookingAttachmentLinearLayout.A00, bookingAttachmentLinearLayout, C01932._name_removed__res_0x7f1e006d);
                                TextView textViewA0D = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b0130);
                                TextView textViewA0D2 = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b012f);
                                textViewA0D.setText(string5);
                                textViewA0D2.setText(strA00);
                                bookingAttachmentLinearLayout.addView(viewA0C);
                                BookingAttachmentLinearLayout.A02(viewA0C, iA0J3);
                            }
                            C4GG c4ggA0T = AbstractC36440HSv.A0T(i8kA0w, C58462jc.class, -118282810, 439049334);
                            while (true) {
                                if (c4ggA0T.hasNext() && (strA0v = (ht4A0V = AbstractC93734aB.A0V(c4ggA0T)).A0v(GraphQLStringDefUtil.A00(), "GraphQLServicesNativeBookingRequestAdditionalInfoKey", 1265525146)) != null) {
                                    if (strA0v.equals("REFERRAL_OFFER_DETAIL")) {
                                        i4 = C01892.fb_ic_offers_outline_24;
                                    } else if (strA0v.equals("NOTES_FOR_CUSTOMER")) {
                                        i4 = C01903.fb_ic_note_16;
                                    } else {
                                        String strA0s = ht4A0V.A0s();
                                        String strA0r = ht4A0V.A0r();
                                        View viewA0C2 = ECF.A0C(bookingAttachmentLinearLayout.A00, bookingAttachmentLinearLayout, C01932._name_removed__res_0x7f1e006d);
                                        TextView textViewA0D3 = ECF.A0D(viewA0C2, R.id._name_removed__res_0x7f0b0130);
                                        TextView textViewA0D4 = ECF.A0D(viewA0C2, R.id._name_removed__res_0x7f0b012f);
                                        textViewA0D3.setText(strA0s);
                                        textViewA0D4.setText(strA0r);
                                        bookingAttachmentLinearLayout.addView(viewA0C2);
                                        BookingAttachmentLinearLayout.A02(viewA0C2, iA0J);
                                    }
                                    BookingAttachmentLinearLayout.A02(BookingAttachmentLinearLayout.A00(bookingAttachmentLinearLayout, ht4A0V.A0s(), ht4A0V.A0r(), i8kA0w.A0t(i3), i4), iA0J);
                                }
                            }
                        }
                    } else if (iOrdinal4 == 6) {
                        C38018I4l c38018I4lB4G4 = i8kA0w.B4G();
                        if (c38018I4lB4G4 != null && bookingAttachmentLinearLayout.A01.mIsPageContext) {
                            C178148Ze.A00(bookingAttachmentLinearLayout.A07, "booking_admin_request_bubble_impression", c38018I4lB4G4.A0m(), null, i8kA0w.A0m());
                        }
                        BookingAttachmentLinearLayout.A03(bookingAttachmentLinearLayout, context.getString(2132019346), i8kA0w.A0t(628709103));
                        BookingAttachmentLinearLayout.A03(bookingAttachmentLinearLayout, context.getString(2132021116), i8kA0w.A0t(875386191));
                        BookingAttachmentLinearLayout.A03(bookingAttachmentLinearLayout, context.getString(2132021115), i8kA0w.A0t(1046221065));
                        C4GG c4ggA0T2 = AbstractC36440HSv.A0T(i8kA0w, C58462jc.class, -118282810, 439049334);
                        while (c4ggA0T2.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0T2);
                            BookingAttachmentLinearLayout.A03(bookingAttachmentLinearLayout, ht4A0V2.A0s(), ht4A0V2.A0r());
                        }
                    } else if (iOrdinal4 == 7) {
                        if (JEV.A00(i8kA0w)) {
                            View viewInflate = bookingAttachmentLinearLayout.A00.inflate(C01932._name_removed__res_0x7f1e0071, (ViewGroup) bookingAttachmentLinearLayout, false);
                            TextView textViewA0D5 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0140);
                            JB4 jb4 = bookingAttachmentLinearLayout.A08;
                            long timeValue6 = i8kA0w.getTimeValue(-1573145462);
                            TimeZone timeZone = bookingAttachmentLinearLayout.A09;
                            C24750yX.A0G(timeZone, 1);
                            String string6 = jb4.A00.getString(2132034542, jb4.A01(timeZone, timeValue6), jb4.A02(timeZone, timeValue6), timeZone.getDisplayName(timeZone.inDaylightTime(ECI.A14(timeValue6)), 0));
                            C24750yX.A0C(string6);
                            textViewA0D5.setText(string6);
                            TextView textViewA0D6 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0137);
                            EnumC40011Iya enumC40011Iya2 = (EnumC40011Iya) i8kA0w.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136);
                            textViewA0D6.setText(enumC40011Iya2 == EnumC40011Iya.CONFIRMED ? i8kA0w.A0t(1957315763) : context.getString(2132018678));
                            if (enumC40011Iya2 == EnumC40011Iya.CANCELLED) {
                                AbstractC36439HSu.A0z(context, textViewA0D5, C01872._name_removed__res_0x7f1801a5);
                                AbstractC36439HSu.A0z(context, textViewA0D6, C01872._name_removed__res_0x7f1800df);
                            }
                            bookingAttachmentLinearLayout.addView(viewInflate);
                        }
                    }
                }
                C39217IjN c39217IjN = new C39217IjN(context);
                c39217IjN.A03 = C271818c.A00(101175);
                c39217IjN.A02 = AbstractC93744aC.A0H();
                c39217IjN.A07 = (C40452JEv) AbstractC272018e.A05(115117);
                c39217IjN.A04 = (JEU) AbstractC272018e.A05(115116);
                c39217IjN.A01 = (C02P) AbstractC93734aB.A11();
                c39217IjN.setOrientation(1);
                c39217IjN.setGravity(8388613);
                Context context2 = c39217IjN.getContext();
                c39217IjN.A00 = LayoutInflater.from(context2);
                EnumC198249Yf enumC198249Yf4 = (EnumC198249Yf) i8vBHs.A0h(enumC198249Yf, -1084549419);
                EnumC40011Iya enumC40011Iya3 = (EnumC40011Iya) i8kA0w.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136);
                if (enumC40011Iya3 != null && i8kA0w.A0V(C58462jc.class, 883647735) != null && i8kA0w.B4G() != null && enumC198249Yf4 != null) {
                    if (!JEV.A00(i8kA0w) || EnumC40011Iya.CONFIRMED != enumC40011Iya3) {
                        int iOrdinal5 = enumC198249Yf4.ordinal();
                        if (iOrdinal5 == 1) {
                            C39217IjN.A01(c39217IjN);
                            C39217IjN.A00(c39217IjN, context2.getResources().getString(2132035266)).setOnClickListener(((ViewerContext) AbstractC272018e.A07(context2, 66264)).mIsPageContext ? new K08(11, fbUserSession, i8kA0w, c39217IjN) : new K0A(i8kA0w, c39217IjN, 49));
                        } else if (iOrdinal5 != 6) {
                            if (iOrdinal5 == 7) {
                                boolean z = ((ViewerContext) AbstractC272018e.A07(context2, 66264)).mIsPageContext;
                                boolean z2 = ((ViewerContext) AbstractC272018e.A07(context2, 66264)).mIsPageContext;
                                if (z) {
                                    AnonymousClass066.A04(z2);
                                    int iOrdinal6 = enumC40011Iya3.ordinal();
                                    if (iOrdinal6 == 8 || iOrdinal6 == 2) {
                                        C39217IjN.A01(c39217IjN);
                                        betterTextViewA003 = C39217IjN.A00(c39217IjN, context2.getResources().getString(2132035266));
                                        k0a = new K08(11, fbUserSession, i8kA0w, c39217IjN);
                                        betterTextViewA003.setOnClickListener(k0a);
                                        enumC39978Ixz = (EnumC39978Ixz) i8kA0w.A0h(EnumC39978Ixz.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1732253341);
                                        boolean booleanValue = i8kA0w.getBooleanValue(-659407771);
                                        C24750yX.A0G(enumC39978Ixz, 0);
                                        if (enumC39978Ixz != EnumC39978Ixz.NO_CALENDAR_SYNC && (((iOrdinal = enumC39978Ixz.ordinal()) == 1 || iOrdinal != 3) && !booleanValue && (c38018I4lB4G = i8kA0w.B4G()) != null && (treeJNIA0L = c38018I4lB4G.A0L(363582902, C58462jc.class, -455449118)) != null && !treeJNIA0L.getBooleanValue(299538193))) {
                                            betterTextViewA002 = C39217IjN.A00(c39217IjN, context2.getResources().getString(2132031039));
                                            i2 = 50;
                                            K0A.A02(betterTextViewA002, i8kA0w, c39217IjN, i2);
                                        }
                                    }
                                } else {
                                    AnonymousClass066.A04(!z2);
                                    if (enumC40011Iya3 == EnumC40011Iya.CONFIRMED) {
                                        C39217IjN.A01(c39217IjN);
                                        betterTextViewA003 = C39217IjN.A00(c39217IjN, context2.getResources().getString(2132035266));
                                        k0a = new K0A(i8kA0w, c39217IjN, 49);
                                        betterTextViewA003.setOnClickListener(k0a);
                                        enumC39978Ixz = (EnumC39978Ixz) i8kA0w.A0h(EnumC39978Ixz.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1732253341);
                                        boolean booleanValue2 = i8kA0w.getBooleanValue(-659407771);
                                        C24750yX.A0G(enumC39978Ixz, 0);
                                        if (enumC39978Ixz != EnumC39978Ixz.NO_CALENDAR_SYNC) {
                                            betterTextViewA002 = C39217IjN.A00(c39217IjN, context2.getResources().getString(2132031039));
                                            i2 = 50;
                                            K0A.A02(betterTextViewA002, i8kA0w, c39217IjN, i2);
                                        }
                                    }
                                }
                            }
                        } else if (((ViewerContext) AbstractC272018e.A07(context2, 66264)).mIsPageContext && enumC40011Iya3 == EnumC40011Iya.REQUESTED) {
                            C39217IjN.A01(c39217IjN);
                            if (i8kA0w.A0h(EnumC39977Ixy.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -994421482) == EnumC39977Ixy.ADMIN_SCHEDULE_DECLINE) {
                                betterTextViewA00 = C39217IjN.A00(c39217IjN, context2.getString(2132031045));
                                i = 47;
                            } else if (i8kA0w.getTimeValue(-1573145462) > AbstractC93734aB.A07(C18P.A0D(c39217IjN.A02))) {
                                betterTextViewA00 = C39217IjN.A00(c39217IjN, context2.getResources().getString(2132031044));
                                i = 46;
                            }
                            K0A.A02(betterTextViewA00, i8kA0w, c39217IjN, i);
                            betterTextViewA002 = C39217IjN.A00(c39217IjN, context2.getString(2132031042));
                            i2 = 48;
                            K0A.A02(betterTextViewA002, i8kA0w, c39217IjN, i2);
                        }
                    } else if (c39217IjN.A01 != C02P.A0X) {
                        C39217IjN.A01(c39217IjN);
                        K09.A01(C39217IjN.A00(c39217IjN, context2.getString(2132021938)), c39217IjN, 114);
                    }
                }
                AbstractC36437HSs.A1J(c39217IjN, -1, -2);
                c39217IjN.A05 = new C42587KDh(bookingAttachmentLinearLayout);
                c39217IjN.A06 = bookingAttachmentLinearLayout.A06;
                bookingAttachmentLinearLayout.addView(c39217IjN);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        customRelativeLayout.setVisibility(8);
        bookingAttachmentLinearLayout.A05 = new C42588KDi(bookingAttachmentLinearLayout, c38842Ib0, customRelativeLayout);
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        C38842Ib0 c38842Ib0 = new C38842Ib0(context);
        AbstractC39202Ij8.A02(c38842Ib0);
        c38842Ib0.A0T(C01932._name_removed__res_0x7f1e00b8);
        return new C38830Iao(c38842Ib0);
    }
}
