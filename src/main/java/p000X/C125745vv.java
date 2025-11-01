package p000X;

import android.os.Bundle;
import java.util.Set;

/* renamed from: X.5vv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C125745vv {
    public final int A00;
    public final Bundle A01;
    public final CharSequence A02;
    public final String A03;
    public final Set A04;
    public final boolean A05;
    public final CharSequence[] A06;

    public C125745vv(Bundle bundle, CharSequence charSequence, String str, Set set, CharSequence[] charSequenceArr, int i, boolean z) {
        this.A03 = str;
        this.A02 = charSequence;
        this.A06 = charSequenceArr;
        this.A05 = z;
        this.A00 = i;
        this.A01 = bundle;
        this.A04 = set;
        if (i == 2 && !z) {
            throw AnonymousClass001.A0L("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }
}
