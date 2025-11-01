package p000X;

import com.facebook.rsys.environmentvariables.gen.EnvironmentVariablesProxy;
import com.facebook.rsys.execution.gen.TaskExecutor;
import kotlin.jvm.functions.Function0;

/* renamed from: X.912, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass912 extends C0JW {
    public final AnonymousClass916 A00;
    public final EnvironmentVariablesProxy A01;
    public final TaskExecutor A02;
    public final TaskExecutor A03;
    public final Function0 A04;
    public final boolean A05;

    public AnonymousClass912(AnonymousClass916 anonymousClass916, EnvironmentVariablesProxy environmentVariablesProxy, TaskExecutor taskExecutor, TaskExecutor taskExecutor2, Function0 function0, boolean z) {
        this.A01 = environmentVariablesProxy;
        this.A03 = taskExecutor;
        this.A02 = taskExecutor2;
        this.A00 = anonymousClass916;
        this.A04 = function0;
        this.A05 = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass912) {
                AnonymousClass912 anonymousClass912 = (AnonymousClass912) obj;
                if (!C24750yX.areEqual(this.A01, anonymousClass912.A01) || !C24750yX.areEqual(this.A03, anonymousClass912.A03) || !C24750yX.areEqual(this.A02, anonymousClass912.A02) || !C24750yX.areEqual(this.A00, anonymousClass912.A00) || !C24750yX.areEqual(this.A04, anonymousClass912.A04) || this.A05 != anonymousClass912.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((((AnonymousClass002.A03(this.A03, C18N.A06(this.A01)) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A04)) * 31 * 31 * 31 * 31, this.A05);
    }
}
