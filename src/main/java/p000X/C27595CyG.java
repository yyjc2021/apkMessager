package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.CyG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27595CyG {
    public final ThreadKey A00;
    public final ImmutableList A01;
    public final String A02;
    public final String A03;

    public C27595CyG(ThreadKey threadKey, ImmutableList immutableList, String str, String str2) {
        this.A01 = immutableList;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = threadKey;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27595CyG) {
                C27595CyG c27595CyG = (C27595CyG) obj;
                if (!C24750yX.areEqual(this.A01, c27595CyG.A01) || !C24750yX.areEqual(this.A02, c27595CyG.A02) || !C24750yX.areEqual(this.A03, c27595CyG.A03) || !C24750yX.areEqual(this.A00, c27595CyG.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A03(this.A01))));
    }
}
