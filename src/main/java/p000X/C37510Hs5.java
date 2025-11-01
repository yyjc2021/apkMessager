package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.media.folder.Folder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hs5 */
/* loaded from: classes8.dex */
public final class C37510Hs5 extends C4K7 {
    public Context A00;
    public FbUserSession A01;
    public HTL A02;
    public HTL A03;
    public C0M4 A04;
    public JM4 A05;
    public JM5 A06;
    public InterfaceC44522Ky4 A07;
    public MigColorScheme A08;
    public Integer A09;
    public List A0A;
    public List A0B;

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) throws Resources.NotFoundException {
        AbstractC37605Hte abstractC37605Hte;
        boolean z;
        C38773IYl c38773IYl;
        Uri uri;
        String string;
        int i2;
        C38774IYm c38774IYm;
        Uri uri2;
        String string2;
        int i3;
        TextView textView;
        String strValueOf;
        int i4 = c44c.A01;
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw C18O.A0V("Unsupported view type ", i4);
                }
                if (!(c44c instanceof C37593HtR)) {
                    throw C18O.A0V("folder holder not matched ", 3);
                }
                C37593HtR c37593HtR = (C37593HtR) c44c;
                C40193J4h c40193J4h = (C40193J4h) this.A0A.get(i - (this.A0B.isEmpty() ? 0 : this.A0B.size() + 1));
                c37593HtR.A02.setImageDrawable(c40193J4h.A01);
                TextView textView2 = c37593HtR.A03;
                String str = c40193J4h.A02;
                textView2.setText(str);
                c37593HtR.A00 = c40193J4h.A00;
                View view = c37593HtR.A01;
                view.setContentDescription(str);
                view.setOnClickListener(new ViewOnClickListenerC42197JzG(c37593HtR));
                AbstractC22355AkG.A16(c37593HtR.A03, c37593HtR.A05);
                View view2 = c37593HtR.A01;
                Integer num = c37593HtR.A06;
                AbstractC165617oR.A11(view2, num != null ? num.intValue() : c37593HtR.A05.BHB());
                c37593HtR.A04 = this.A05;
                MigColorScheme migColorScheme = this.A08;
                c37593HtR.A05 = migColorScheme;
                AbstractC22355AkG.A16(c37593HtR.A03, migColorScheme);
                View view3 = c37593HtR.A01;
                Integer num2 = c37593HtR.A06;
                AbstractC165617oR.A11(view3, num2 != null ? num2.intValue() : c37593HtR.A05.BHB());
                return;
            }
            if (!(c44c instanceof AbstractC37605Hte)) {
                throw C18O.A0V("folder holder not matched ", 2);
            }
            abstractC37605Hte = (AbstractC37605Hte) c44c;
            Folder folder = (Folder) this.A0B.get(i - 1);
            z = abstractC37605Hte instanceof C38774IYm;
            if (z) {
                c38774IYm = (C38774IYm) abstractC37605Hte;
                ((AbstractC37605Hte) c38774IYm).A00 = folder;
                uri2 = folder.A02;
                string2 = folder.A03;
                i3 = folder.A00;
                C53G c53gA0P = AbstractC165627oS.A0P();
                ((HTF) c53gA0P).A07 = c38774IYm.A06;
                AbstractC1286864n.A01(uri2, c38774IYm.A05, AbstractC22352AkD.A0G(c53gA0P), c38774IYm.A04);
                View view4 = c38774IYm.A01;
                view4.setOnClickListener(new ViewOnClickListenerC42198JzH(c38774IYm));
                view4.setContentDescription(c38774IYm.A00.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120066, i3, AnonymousClass001.A1a(string2, i3)));
                c38774IYm.A02.setText(string2);
                textView = c38774IYm.A03;
                strValueOf = String.valueOf(i3);
            } else {
                c38773IYl = (C38773IYl) abstractC37605Hte;
                ((AbstractC37605Hte) c38773IYl).A00 = folder;
                uri = folder.A02;
                string = folder.A03;
                i2 = folder.A00;
                C53F c53f = c38773IYl.A06;
                CallerContext callerContext = c38773IYl.A05;
                View view5 = c38773IYl.A02;
                AbstractC1286864n.A01(uri, view5, c53f, callerContext);
                view5.setVisibility(0);
                View view6 = c38773IYl.A01;
                view6.setOnClickListener(new ViewOnClickListenerC42198JzH(c38773IYl));
                Context context = c38773IYl.A00;
                Resources resources = context.getResources();
                Integer numValueOf = Integer.valueOf(i2);
                view6.setContentDescription(resources.getQuantityString(R.plurals._name_removed__res_0x7f120066, i2, string, numValueOf));
                c38773IYl.A03.setText(string);
                textView = c38773IYl.A04;
                strValueOf = context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120067, i2, numValueOf);
            }
        } else {
            if (!(c44c instanceof AbstractC37605Hte)) {
                throw C18O.A0V("folder holder not matched ", 1);
            }
            abstractC37605Hte = (AbstractC37605Hte) c44c;
            List list = this.A0B;
            z = abstractC37605Hte instanceof C38774IYm;
            if (z) {
                c38774IYm = (C38774IYm) abstractC37605Hte;
                ((AbstractC37605Hte) c38774IYm).A00 = null;
                uri2 = ((Folder) C18N.A0p(list)).A02;
                string2 = c38774IYm.A00.getResources().getString(2132025405);
                Iterator it = list.iterator();
                i3 = 0;
                while (it.hasNext()) {
                    i3 += ((Folder) it.next()).A00;
                }
                C53G c53gA0P2 = AbstractC165627oS.A0P();
                ((HTF) c53gA0P2).A07 = c38774IYm.A06;
                AbstractC1286864n.A01(uri2, c38774IYm.A05, AbstractC22352AkD.A0G(c53gA0P2), c38774IYm.A04);
                View view42 = c38774IYm.A01;
                view42.setOnClickListener(new ViewOnClickListenerC42198JzH(c38774IYm));
                view42.setContentDescription(c38774IYm.A00.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120066, i3, AnonymousClass001.A1a(string2, i3)));
                c38774IYm.A02.setText(string2);
                textView = c38774IYm.A03;
                strValueOf = String.valueOf(i3);
            } else {
                c38773IYl = (C38773IYl) abstractC37605Hte;
                ((AbstractC37605Hte) c38773IYl).A00 = null;
                uri = ((Folder) C18N.A0p(list)).A02;
                string = c38773IYl.A00.getResources().getString(2132025405);
                Iterator it2 = list.iterator();
                i2 = 0;
                while (it2.hasNext()) {
                    i2 += ((Folder) it2.next()).A00;
                }
                C53F c53f2 = c38773IYl.A06;
                CallerContext callerContext2 = c38773IYl.A05;
                View view52 = c38773IYl.A02;
                AbstractC1286864n.A01(uri, view52, c53f2, callerContext2);
                view52.setVisibility(0);
                View view62 = c38773IYl.A01;
                view62.setOnClickListener(new ViewOnClickListenerC42198JzH(c38773IYl));
                Context context2 = c38773IYl.A00;
                Resources resources2 = context2.getResources();
                Integer numValueOf2 = Integer.valueOf(i2);
                view62.setContentDescription(resources2.getQuantityString(R.plurals._name_removed__res_0x7f120066, i2, string, numValueOf2));
                c38773IYl.A03.setText(string);
                textView = c38773IYl.A04;
                strValueOf = context2.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120067, i2, numValueOf2);
            }
        }
        textView.setText(strValueOf);
        abstractC37605Hte.A01 = this.A06;
        MigColorScheme migColorScheme2 = this.A08;
        if (z) {
            C38774IYm c38774IYm2 = (C38774IYm) abstractC37605Hte;
            c38774IYm2.A07 = migColorScheme2;
            C38774IYm.A00(c38774IYm2);
        } else {
            C38773IYl c38773IYl2 = (C38773IYl) abstractC37605Hte;
            c38773IYl2.A07 = migColorScheme2;
            C38773IYl.A00(c38773IYl2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        C38773IYl c38773IYl;
        if (i == 3) {
            View viewInflate = LayoutInflater.from(this.A00).inflate(C01932._name_removed__res_0x7f1e03d8, viewGroup, false);
            MigColorScheme migColorScheme = this.A08;
            Integer num = this.A09;
            C37593HtR c37593HtR = new C37593HtR(viewInflate);
            c37593HtR.A01 = viewInflate;
            c37593HtR.A02 = AbstractC36436HSr.A0Q(viewInflate, R.id._name_removed__res_0x7f0b0a00);
            c37593HtR.A03 = AbstractC165607oQ.A0B(viewInflate, R.id._name_removed__res_0x7f0b06e0);
            c37593HtR.A05 = migColorScheme;
            c37593HtR.A06 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c37593HtR;
        }
        this.A04.get();
        boolean zA1X = C18N.A1X(C1CO.A0B(this.A01, 0), 36315056589972896L);
        Context context = this.A00;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        try {
            if (zA1X) {
                View viewInflate2 = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e03d7, viewGroup, false);
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f1900e3);
                HTL htl = this.A02;
                C78303kQ c78303kQ = new C78303kQ(dimensionPixelSize, dimensionPixelSize);
                MigColorScheme migColorScheme2 = this.A08;
                Integer num2 = this.A09;
                AbstractC272018e.A0F(htl);
                C38773IYl c38773IYl2 = new C38773IYl(viewInflate2);
                c38773IYl2.A05 = CallerContext.A0A(C38773IYl.class, "folder_item", "folder_item");
                Context contextA00 = FbInjector.A00();
                c38773IYl2.A00 = contextA00;
                c38773IYl2.A01 = viewInflate2;
                c38773IYl2.A07 = migColorScheme2;
                c38773IYl2.A08 = num2;
                int iA07 = AbstractC36436HSr.A07(contextA00.getResources());
                C53G c53gA0E = AbstractC165607oQ.A0E();
                ((HTF) c53gA0E).A07 = c78303kQ;
                float f = iA07;
                ((HTF) c53gA0E).A05 = C53U.A01(f, f, f, f);
                c38773IYl2.A06 = AbstractC22352AkD.A0G(c53gA0E);
                c38773IYl2.A02 = AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b08c7);
                c38773IYl2.A03 = AbstractC36435HSq.A0l(viewInflate2, R.id._name_removed__res_0x7f0b08ca);
                c38773IYl2.A04 = AbstractC36435HSq.A0l(viewInflate2, R.id._name_removed__res_0x7f0b08cb);
                C38773IYl.A00(c38773IYl2);
                c38773IYl = c38773IYl2;
            } else {
                View viewInflate3 = layoutInflaterFrom.inflate(C01932._name_removed__res_0x7f1e03d9, viewGroup, false);
                int iA08 = AbstractC36436HSr.A08(context.getResources());
                HTL htl2 = this.A03;
                C78303kQ c78303kQ2 = new C78303kQ(iA08, iA08);
                MigColorScheme migColorScheme3 = this.A08;
                Integer num3 = this.A09;
                AbstractC272018e.A0F(htl2);
                C38774IYm c38774IYm = new C38774IYm(viewInflate3);
                c38774IYm.A04 = CallerContext.A0A(C38774IYm.class, "folder_item", "folder_item");
                c38774IYm.A00 = FbInjector.A00();
                c38774IYm.A01 = viewInflate3;
                c38774IYm.A07 = migColorScheme3;
                c38774IYm.A08 = num3;
                c38774IYm.A06 = c78303kQ2;
                c38774IYm.A05 = (ImageViewWithAspectRatio) AbstractC07540Bh.A02(viewInflate3, R.id._name_removed__res_0x7f0b08c7);
                c38774IYm.A02 = AbstractC36435HSq.A0l(viewInflate3, R.id._name_removed__res_0x7f0b08ca);
                c38774IYm.A03 = AbstractC36435HSq.A0l(viewInflate3, R.id._name_removed__res_0x7f0b08cb);
                C38774IYm.A00(c38774IYm);
                c38773IYl = c38774IYm;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c38773IYl;
        } finally {
            AbstractC272018e.A0D();
        }
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return (this.A0B.isEmpty() ? 0 : this.A0B.size() + 1) + this.A0A.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        int size = this.A0B.size();
        if (size == 0) {
            return 3;
        }
        if (i == 0) {
            return 1;
        }
        return i <= size ? 2 : 3;
    }
}
