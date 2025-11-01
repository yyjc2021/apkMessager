package p000X;

import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.8eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C180688eh {
    public final MontageBucketInfo A00;
    public final MessageDeepLinkInfo A01;
    public final ImmutableCollection A02;
    public final ImmutableList A03;
    public final ImmutableList A04;
    public final ImmutableSet A05;
    public final boolean A06;

    public C180688eh(MontageBucketInfo montageBucketInfo, MessageDeepLinkInfo messageDeepLinkInfo, ImmutableCollection immutableCollection, ImmutableList immutableList, ImmutableList immutableList2, ImmutableSet immutableSet, boolean z) {
        C24750yX.A0G(immutableList2, 2);
        this.A04 = immutableList;
        this.A03 = immutableList2;
        this.A02 = immutableCollection;
        this.A05 = immutableSet;
        this.A00 = montageBucketInfo;
        this.A06 = z;
        this.A01 = messageDeepLinkInfo;
    }
}
