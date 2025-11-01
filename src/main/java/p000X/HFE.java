package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class HFE implements Runnable {
    public static final String __redex_internal_original_name = "ChannelsDirectJoinToast$show$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ LL8 A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ C32798Fc6 A04;
    public final /* synthetic */ MigColorScheme A05;

    @NeverInline
    public HFE(Context context, View view, LL8 ll8, ThreadKey threadKey, C32798Fc6 c32798Fc6, MigColorScheme migColorScheme) {
        this.A04 = c32798Fc6;
        this.A01 = view;
        this.A05 = migColorScheme;
        this.A00 = context;
        this.A03 = threadKey;
        this.A02 = ll8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32798Fc6 c32798Fc6 = this.A04;
        C93834aM c93834aM = (C93834aM) C273418w.A0D(c32798Fc6.A04);
        View view = this.A01;
        MigColorScheme migColorScheme = this.A05;
        Context context = this.A00;
        c93834aM.A01(new GaD(17, this.A02, this.A03, c32798Fc6), view, migColorScheme, null, C18N.A0t(context, 2132031200), context.getString(2132031199), 0);
    }
}
