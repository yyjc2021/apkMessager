package p000X;

import android.os.Debug;
import java.io.IOException;

/* renamed from: X.4Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C92744Vz implements C4ZW {
    @Override // p000X.C4ZW
    public int dumpJavaHeap(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, StringBuilder sb) throws IOException {
        Debug.dumpHprofData(charSequence.toString());
        return 0;
    }

    @Override // p000X.C4ZW
    public /* synthetic */ int dumpJavaHeapAsync(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, StringBuilder sb, boolean z) throws IOException {
        Debug.dumpHprofData(charSequence.toString());
        return 0;
    }

    @Override // p000X.C4ZW
    public /* synthetic */ void initialize(boolean z, boolean z2, int i) {
    }

    @Override // p000X.C4ZW
    public /* synthetic */ void prepareForDump(C80553oX c80553oX, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
    }

    @Override // p000X.C4ZW
    public /* synthetic */ int waitForDump(StringBuilder sb) {
        return 0;
    }
}
