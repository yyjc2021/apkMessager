package com.facebook.messaging.reels.dal;

import com.facebook.messaging.reels.unreadviewer.model.UnreadReelsViewerModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC066207a;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C6FC;
import p000X.C6FH;
import p000X.C78923lg;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.reels.dal.MsysUnreadReelsLoader$startLoad$1$onCompletion$1", m489f = "MsysUnreadReelsLoader.kt", i = {0}, m490l = {179}, m491m = "invokeSuspend", n = {"destination$iv$iv"}, s = {"L$2"})
/* loaded from: classes6.dex */
public final class MsysUnreadReelsLoader$startLoad$1$onCompletion$1 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $isPogViewed;
    public final /* synthetic */ boolean $isUnreadReelsSettingDisabled;
    public final /* synthetic */ C6FH $unreadReelsResult;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ MsysUnreadReelsLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsysUnreadReelsLoader$startLoad$1$onCompletion$1(C6FH c6fh, MsysUnreadReelsLoader msysUnreadReelsLoader, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.this$0 = msysUnreadReelsLoader;
        this.$unreadReelsResult = c6fh;
        this.$isUnreadReelsSettingDisabled = z;
        this.$isPogViewed = z2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new MsysUnreadReelsLoader$startLoad$1$onCompletion$1(this.$unreadReelsResult, this.this$0, interfaceC09350Kg, this.$isUnreadReelsSettingDisabled, this.$isPogViewed);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MsysUnreadReelsLoader$startLoad$1$onCompletion$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0039 -> B:6:0x001c). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MsysUnreadReelsLoader msysUnreadReelsLoader;
        C6FH c6fh;
        Collection collectionA0t;
        Iterator it;
        C78923lg c78923lg;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C066307b c066307bA09 = AbstractC066207a.A09(0, Math.min(C18N.A08(AbstractC165617oR.A0Q(this.this$0.A04), 72623267000747343L), C18N.A04(this.$unreadReelsResult)));
            msysUnreadReelsLoader = this.this$0;
            c6fh = this.$unreadReelsResult;
            collectionA0t = AnonymousClass001.A0t();
            it = c066307bA09.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            it = (Iterator) this.L$3;
            collectionA0t = (Collection) this.L$2;
            c6fh = (C6FH) this.L$1;
            msysUnreadReelsLoader = (MsysUnreadReelsLoader) this.L$0;
            C0AX.A01(obj);
            if (obj != null) {
                collectionA0t.add(obj);
            }
            if (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                this.L$0 = msysUnreadReelsLoader;
                this.L$1 = c6fh;
                this.L$2 = collectionA0t;
                this.L$3 = it;
                this.label = 1;
                obj = MsysUnreadReelsLoader.A00(c6fh, msysUnreadReelsLoader, this, iA03);
                if (obj == c0ay) {
                    return c0ay;
                }
                if (obj != null) {
                }
                if (it.hasNext()) {
                    List list = (List) collectionA0t;
                    if (!list.isEmpty() && C18N.A1X(AbstractC165617oR.A0Q(this.this$0.A04), 72341792023912138L) && (c78923lg = this.this$0.A00) != null) {
                        c78923lg.A00(new UnreadReelsViewerModel(this.$isUnreadReelsSettingDisabled ? C17700kr.A00 : C18N.A0d(list), this.$isPogViewed));
                    }
                    C6FC.A00(C0RG.A0C, AbstractC22352AkD.A0k(list.size()));
                    return C0Es.A00;
                }
            }
        }
    }
}
