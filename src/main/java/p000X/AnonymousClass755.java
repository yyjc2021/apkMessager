package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.755, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass755 implements ComposerEvent {
    public final ImmutableList A00;
    public final Integer A01;
    public final String A02;
    public final String A03;
    public final boolean A04;
    public final int A05;
    public final Throwable A06;

    @NeverInline
    public AnonymousClass755(ImmutableList immutableList, Integer num, String str, String str2, Throwable th, int i, boolean z) {
        C2N6.A07(num, "event");
        this.A01 = num;
        this.A06 = th;
        this.A02 = str;
        C2N6.A07(str2, "rankingId");
        this.A03 = str2;
        this.A05 = i;
        this.A00 = immutableList;
        this.A04 = z;
    }

    @Override // p000X.InterfaceC89144Dq
    public /* synthetic */ String A3X() {
        throw AnonymousClass001.A0P("STUB!\nIf you've reached this, something went wrong, but this method is not the problem.\nThe generatedid compiler plugin probably was not run on this class, or failed to find\nthe @GenerateId annotation on it.");
    }

    @Override // p000X.InterfaceC872644c
    public /* synthetic */ List B4S() {
        return null;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean B9X() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public /* synthetic */ boolean BAe() {
        return false;
    }

    @Override // com.facebook.xapp.messaging.composer.event.ComposerEvent
    public String BKa() {
        return "ContentSearchOnQueryFinishedEvent";
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass755) {
                AnonymousClass755 anonymousClass755 = (AnonymousClass755) obj;
                if (this.A01 == anonymousClass755.A01 && C24750yX.areEqual(this.A06, anonymousClass755.A06) && C24750yX.areEqual(this.A02, anonymousClass755.A02) && C24750yX.areEqual(this.A03, anonymousClass755.A03) && this.A05 == anonymousClass755.A05 && C24750yX.areEqual(this.A00, anonymousClass755.A00)) {
                    "ContentSearchOnQueryFinishedEvent".equals("ContentSearchOnQueryFinishedEvent");
                    if (this.A04 != anonymousClass755.A04) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C18N.A07("ContentSearchOnQueryFinishedEvent", C2N6.A04(this.A00, (C2N6.A04(this.A03, C2N6.A04(this.A02, C2N6.A04(this.A06, this.A01.intValue() + 31))) * 31) + this.A05) * 31), this.A04);
    }
}
