package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* renamed from: X.Kax, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class CallableC43215Kax implements Callable {
    public final /* synthetic */ JKK A00;
    public final /* synthetic */ Function A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ List A04;

    public CallableC43215Kax(JKK jkk, Function function, String str, String str2, List list) {
        this.A00 = jkk;
        this.A03 = str;
        this.A04 = list;
        this.A02 = str2;
        this.A01 = function;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws ExecutionException, InterruptedException, TimeoutException {
        C0M4 c0m4 = this.A00.A00;
        C18N.A0V(c0m4).markerPoint(48889857, AbstractC10760Rg.A0Z(this.A03, "_end"));
        ImmutableList.Builder builder = ImmutableList.builder();
        int i = 0;
        while (true) {
            List list = this.A04;
            if (i >= list.size()) {
                break;
            }
            Future future = (Future) list.get(i);
            if (!future.isCancelled()) {
                try {
                    Object obj = future.get(1L, TimeUnit.MILLISECONDS);
                    if (obj != null && obj != C48073Mt8.A03) {
                        builder.add(obj);
                    }
                } catch (InterruptedException | ExecutionException | TimeoutException e) {
                    C18960nH.A0I("CloakingImageInferenceCallback", "Cloaking image download error [%s]", e);
                }
            }
            i++;
        }
        ImmutableList immutableListBuild = builder.build();
        if (immutableListBuild.isEmpty()) {
            return Collections.emptyList();
        }
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
        String str = this.A02;
        quickPerformanceLoggerA0V.markerPoint(48889857, AbstractC10760Rg.A0Z(str, "_begin"));
        C18N.A0V(c0m4).markerAnnotate(48889857, AbstractC10760Rg.A0Z(str, "_count_annotation"), Integer.toString(immutableListBuild.size()));
        Object objApply = this.A01.apply(immutableListBuild);
        C18N.A0V(c0m4).markerPoint(48889857, AbstractC10760Rg.A0Z(str, "_end"));
        return objApply;
    }
}
