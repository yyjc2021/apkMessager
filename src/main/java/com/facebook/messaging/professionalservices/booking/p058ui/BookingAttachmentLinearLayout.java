package com.facebook.messaging.professionalservices.booking.p058ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomLinearLayout;
import java.util.TimeZone;
import p000X.AbstractC07540Bh;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36440HSv;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C178148Ze;
import p000X.C272118f;
import p000X.C40765JRk;
import p000X.C45801zo;
import p000X.ECF;
import p000X.EnumC41571rt;
import p000X.HTL;
import p000X.InterfaceC44106KrC;
import p000X.JB4;

/* loaded from: classes8.dex */
public class BookingAttachmentLinearLayout extends CustomLinearLayout {
    public LayoutInflater A00;
    public ViewerContext A01;
    public ImageBlockLayout A02;
    public HTL A03;
    public C0M4 A04;
    public InterfaceC44106KrC A05;
    public C40765JRk A06;
    public C178148Ze A07;
    public JB4 A08;
    public TimeZone A09;
    public C0M4 A0A;

    public BookingAttachmentLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A09 = TimeZone.getDefault();
        A01();
    }

    public static View A00(BookingAttachmentLinearLayout bookingAttachmentLinearLayout, String str, String str2, String str3, int i) {
        View viewInflate = bookingAttachmentLinearLayout.A00.inflate(C01932._name_removed__res_0x7f1e006d, (ViewGroup) bookingAttachmentLinearLayout, false);
        ImageView imageViewA0k = AbstractC36435HSq.A0k(viewInflate, R.id._name_removed__res_0x7f0b012d);
        TextView textViewA0D = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b0130);
        TextView textViewA0D2 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b012f);
        TextView textViewA0D3 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b012e);
        Context context = bookingAttachmentLinearLayout.getContext();
        int iA06 = AbstractC36440HSv.A06(context);
        imageViewA0k.setImageDrawable(((C45801zo) bookingAttachmentLinearLayout.A0A.get()).A01(i, AbstractC22353AkE.A03(context, EnumC41571rt.A1x)));
        imageViewA0k.setPadding(iA06, iA06, iA06, iA06);
        textViewA0D.setText(str);
        textViewA0D2.setText(str2);
        textViewA0D3.setVisibility(str3 == null ? 8 : 0);
        textViewA0D3.setText(str3);
        bookingAttachmentLinearLayout.addView(viewInflate);
        return viewInflate;
    }

    private void A01() {
        this.A0A = AbstractC36436HSr.A0c();
        this.A04 = AbstractC93744aC.A0H();
        this.A03 = AbstractC36435HSq.A0s(682);
        Context context = getContext();
        this.A01 = (ViewerContext) AbstractC272018e.A07(context, 66264);
        this.A08 = (JB4) AbstractC272018e.A07(context, 115112);
        this.A07 = (C178148Ze) C272118f.A01(115201);
        A0E(C01932._name_removed__res_0x7f1e00b9);
        this.A00 = LayoutInflater.from(context);
        this.A02 = (ImageBlockLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0de8);
    }

    public static void A02(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom() + i);
    }

    public static void A03(BookingAttachmentLinearLayout bookingAttachmentLinearLayout, String str, String str2) {
        if (AbstractC29281Ij.A0A(str2)) {
            return;
        }
        bookingAttachmentLinearLayout.A00.inflate(C01932._name_removed__res_0x7f1e00b7, (ViewGroup) bookingAttachmentLinearLayout, true);
        View viewA0C = ECF.A0C(bookingAttachmentLinearLayout.A00, bookingAttachmentLinearLayout, C01932._name_removed__res_0x7f1e00ba);
        ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b135d).setText(str);
        ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b135e).setText(str2);
        bookingAttachmentLinearLayout.addView(viewA0C);
    }

    public BookingAttachmentLinearLayout(Context context) {
        super(context);
        this.A09 = TimeZone.getDefault();
        A01();
    }

    public BookingAttachmentLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A09 = TimeZone.getDefault();
        A01();
    }
}
