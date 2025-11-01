package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ov2 */
/* loaded from: classes10.dex */
public final class C51538Ov2 extends C4K7 implements InterfaceC56185Rxj {
    public Context A00;
    public Intent A01;
    public FbUserSession A02;
    public C53435QHe A03;
    public C48293Myk A04;
    public ImmutableList A05;
    public Comparator A06;

    private void A00() {
        if (this.A05 == null) {
            try {
                PackageManager packageManager = this.A00.getPackageManager();
                List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(this.A01, 65536);
                ArrayList arrayListA0r = C18O.A0r(listQueryIntentActivities);
                for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                    Drawable drawableLoadIcon = ((ComponentInfo) resolveInfo.activityInfo).applicationInfo.loadIcon(packageManager);
                    CharSequence charSequenceLoadLabel = resolveInfo.loadLabel(packageManager);
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    C52553PpM c52553PpM = new C52553PpM();
                    c52553PpM.A01 = drawableLoadIcon;
                    c52553PpM.A02 = charSequenceLoadLabel;
                    c52553PpM.A00 = activityInfo;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0r.add(c52553PpM);
                }
                Collections.sort(arrayListA0r, this.A06);
                this.A05 = ImmutableList.copyOf((Collection) arrayListA0r);
            } catch (Exception e) {
                C18960nH.A0M("ShareSheetIntentAdapter", "Unable to load packages for share sheet %s", e, C18N.A0g());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C51547OvD c51547OvD = (C51547OvD) c44c;
        A00();
        C52553PpM c52553PpM = (C52553PpM) this.A05.get(i);
        c51547OvD.A00.setImageDrawable(c52553PpM.A01);
        c51547OvD.A01.setText(c52553PpM.A02);
        c51547OvD.A0I.setTag(c52553PpM);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        Context context = this.A00;
        Preconditions.checkNotNull(context, "Adapter has not been initialized. Please call init()");
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0717, viewGroup, false);
        viewInflate.setOnClickListener(new ViewOnClickListenerC54167QxX(this.A02, this, 5));
        C51547OvD c51547OvD = new C51547OvD(viewInflate);
        c51547OvD.A00 = (ImageView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b146a);
        c51547OvD.A01 = (TextView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b146b);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51547OvD;
    }

    @Override // p000X.InterfaceC55744Rno
    public Object getItem(int i) {
        A00();
        return this.A05.get(i);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        A00();
        return this.A05.size();
    }
}
