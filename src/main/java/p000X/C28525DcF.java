package p000X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.msys.thread.customization.theme.fragment.ThemeCustomizationPickerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.DcF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28525DcF implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C41681s6 A01;
    public final /* synthetic */ ThemeCustomizationPickerFragment A02;
    public final /* synthetic */ ThreadThemeInfo A03;
    public final /* synthetic */ ImmutableList A04;
    public final /* synthetic */ boolean A05;

    public C28525DcF(C41681s6 c41681s6, ThemeCustomizationPickerFragment themeCustomizationPickerFragment, ThreadThemeInfo threadThemeInfo, ImmutableList immutableList, long j, boolean z) {
        this.A04 = immutableList;
        this.A02 = themeCustomizationPickerFragment;
        this.A01 = c41681s6;
        this.A00 = j;
        this.A03 = threadThemeInfo;
        this.A05 = z;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0H("ThemeCustomizationPickerFragment", "GQL: Failed to fetched theme", th);
        if (this.A05) {
            ThemeCustomizationPickerFragment themeCustomizationPickerFragment = this.A02;
            C27522Cwe c27522Cwe = (C27522Cwe) C273418w.A0D(themeCustomizationPickerFragment.A0K);
            Fragment fragment = themeCustomizationPickerFragment.mParentFragment;
            View view = fragment != null ? fragment.mView : null;
            MigColorScheme migColorScheme = themeCustomizationPickerFragment.A01;
            if (migColorScheme == null) {
                AbstractC22352AkD.A15();
                throw C0RU.createAndThrow();
            }
            c27522Cwe.A00(view, migColorScheme);
            themeCustomizationPickerFragment.A0z();
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        ImmutableList immutableList;
        BTS bts = (BTS) obj;
        if (bts == null || (immutableList = (ImmutableList) bts.A01) == null || immutableList.isEmpty()) {
            return;
        }
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(immutableList));
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            linkedHashMapA0s.put(Long.valueOf(((ThreadThemeInfo) next).A0T), next);
        }
        LinkedHashMap linkedHashMapA04 = C05A.A04(linkedHashMapA0s);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(this.A04);
        while (c4ggA0e.hasNext()) {
            ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) c4ggA0e.next();
            C56772gW c56772gW = new C56772gW(threadThemeInfo);
            ThreadThemeInfo threadThemeInfo2 = (ThreadThemeInfo) linkedHashMapA04.remove(Long.valueOf(threadThemeInfo.A0T));
            if (threadThemeInfo2 != null) {
                c56772gW.A0V = threadThemeInfo2.A0V;
                c56772gW.A07(threadThemeInfo2.BLV());
            }
            builder.add((Object) new ThreadThemeInfo(c56772gW));
        }
        Iterator it2 = linkedHashMapA04.values().iterator();
        while (it2.hasNext()) {
            builder.add(it2.next());
        }
        ThemeCustomizationPickerFragment themeCustomizationPickerFragment = this.A02;
        C273418w.A0E(themeCustomizationPickerFragment.A0L).execute(new RunnableC28884DiL(this.A01, themeCustomizationPickerFragment, this.A03, builder, this.A00));
    }
}
