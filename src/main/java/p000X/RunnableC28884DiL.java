package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DiL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28884DiL implements Runnable {
    public static final String __redex_internal_original_name = "ThemeCustomizationPickerFragment$mayFetchFromGQLAndUpdateComponent$1$onSuccess$3";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ ThemeCustomizationPickerFragment A02;
    public final /* synthetic */ ThreadThemeInfo A03;
    public final /* synthetic */ ImmutableList.Builder A04;

    public RunnableC28884DiL(C41681s6 c41681s6, ThemeCustomizationPickerFragment themeCustomizationPickerFragment, ThreadThemeInfo threadThemeInfo, ImmutableList.Builder builder, long j) {
        this.A02 = themeCustomizationPickerFragment;
        this.A01 = c41681s6;
        this.A00 = j;
        this.A03 = threadThemeInfo;
        this.A04 = builder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ThemeCustomizationPickerFragment themeCustomizationPickerFragment = this.A02;
        C41681s6 c41681s6 = this.A01;
        long j = this.A00;
        ThreadThemeInfo threadThemeInfo = this.A03;
        ImmutableList immutableListA01 = C1C4.A01(this.A04);
        LithoView lithoView = themeCustomizationPickerFragment.A00;
        if (lithoView != null) {
            lithoView.A10(ThemeCustomizationPickerFragment.A06(c41681s6, themeCustomizationPickerFragment, threadThemeInfo, immutableListA01, j));
        }
    }
}
