package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.commerce.model.retail.Receipt;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.HmH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37276HmH extends BaseAdapter {
    public Context A00;
    public FbUserSession A01;
    public List A02;

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.A02.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.A02.get(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0087  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View getView(int i, View view, ViewGroup viewGroup) {
        C39239IkC c39239IkC;
        String strA0t;
        Context context;
        int i2;
        ImmutableList immutableList;
        Uri uri;
        if (view == null) {
            Context context2 = this.A00;
            c39239IkC = new C39239IkC(context2, null, 0);
            c39239IkC.A02 = (J20) AbstractC272018e.A07(context2, 115651);
            c39239IkC.setContentView(C01932._name_removed__res_0x7f1e056e);
            c39239IkC.A00 = AbstractC36436HSr.A0S(c39239IkC, R.id._name_removed__res_0x7f0b1030);
            c39239IkC.A03 = AbstractC93764aE.A0P(c39239IkC, R.id._name_removed__res_0x7f0b102e);
            c39239IkC.A04 = AbstractC93764aE.A0P(c39239IkC, R.id._name_removed__res_0x7f0b102f);
        } else {
            c39239IkC = (C39239IkC) view;
        }
        Receipt receipt = (Receipt) this.A02.get(i);
        c39239IkC.A01 = receipt;
        BetterTextView betterTextView = c39239IkC.A04;
        J20 j20 = c39239IkC.A02;
        Preconditions.checkNotNull(j20);
        int i3 = receipt.A00;
        if (receipt.A0M) {
            context = j20.A00;
            i2 = 2132019543;
        } else {
            if (i3 > 1) {
                strA0t = AbstractC165617oR.A0t(j20.A00.getResources(), Integer.valueOf(i3 - 1), receipt.A0G, 2132019544);
                betterTextView.setText(strA0t);
                immutableList = receipt.A06;
                if (immutableList != null || immutableList.isEmpty() || immutableList.get(0) == 0) {
                    uri = null;
                    c39239IkC.A03.setText((CharSequence) null);
                } else {
                    PlatformGenericAttachmentItem platformGenericAttachmentItem = (PlatformGenericAttachmentItem) immutableList.get(0);
                    String str = platformGenericAttachmentItem.A0G;
                    uri = platformGenericAttachmentItem.A03;
                    c39239IkC.A03.setText(str);
                }
                c39239IkC.A00.A08(uri, AbstractC93744aC.A0C(c39239IkC));
                return c39239IkC;
            }
            context = j20.A00;
            i2 = 2132020284;
        }
        strA0t = C18O.A0f(context, receipt.A0G, i2);
        betterTextView.setText(strA0t);
        immutableList = receipt.A06;
        if (immutableList != null) {
            uri = null;
            c39239IkC.A03.setText((CharSequence) null);
        }
        c39239IkC.A00.A08(uri, AbstractC93744aC.A0C(c39239IkC));
        return c39239IkC;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean isEmpty() {
        return this.A02.isEmpty();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return true;
    }
}
