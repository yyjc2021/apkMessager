package p000X;

import com.facebook.presence.note.msys.fetcher.MsysNotesFetcher;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.presence.note.msys.fetcher.MsysNotesFetcher", m489f = "MsysNotesFetcher.kt", i = {0, 1, 2, 2}, m490l = {87, 94, 107}, m491m = "fetchNotes", n = {"this", "this", "this", "notes"}, s = {"L$0", "L$0", "L$0", "L$1"})
/* renamed from: X.2uS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63662uS extends C0M7 {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MsysNotesFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C63662uS(MsysNotesFetcher msysNotesFetcher, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = msysNotesFetcher;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A06(this);
    }
}
