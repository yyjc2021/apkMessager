package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.selfremediation.restrict.bottomsheet.data.RestrictUserBottomSheetUserModel;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.datasource.event.DataSourceComposerEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.replacement.event.CtaClickEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149786yH implements InterfaceC164527mK {
    public C0M4 A00;
    public HashSet A01;
    public boolean A02;
    public final Context A03;
    public final C0X0 A04;
    public final FbUserSession A05;
    public final ThreadKey A06;
    public final C146906tL A07 = new C146906tL();

    /* JADX WARN: Multi-variable type inference failed */
    public C149786yH(C149776yG c149776yG) {
        ThreadKey threadKey = c149776yG.A03;
        ThreadKey threadKey2 = threadKey;
        if (threadKey != null) {
            this.A06 = threadKey;
            C0X0 c0x0 = c149776yG.A01;
            threadKey2 = c0x0;
            if (c0x0 != 0) {
                this.A04 = c0x0;
                Context context = c149776yG.A00;
                threadKey2 = context;
                if (context != 0) {
                    this.A03 = context;
                    FbUserSession fbUserSession = c149776yG.A02;
                    threadKey2 = fbUserSession;
                    if (fbUserSession != 0) {
                        this.A05 = fbUserSession;
                        this.A01 = null;
                        return;
                    }
                }
            }
        }
        Preconditions.checkNotNull(threadKey2);
        throw C0RU.createAndThrow();
    }

    private void A00(C137236bs c137236bs) {
        if (this.A02) {
            return;
        }
        this.A00 = new C271918d(c137236bs.A00, 131341);
        this.A02 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(DataSourceComposerEvent.class, CtaClickEvent.class));
        this.A01 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "RestrictorComposerActionMenuPlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ad  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof DataSourceComposerEvent) {
            Object obj = ((DataSourceComposerEvent) composerEvent).A00;
            if (obj instanceof C60X) {
                A00(c137236bs);
                ThreadKey threadKey = this.A06;
                FbUserSession fbUserSession = this.A05;
                Context context = this.A03;
                Object obj2 = this.A00.get();
                C146906tL c146906tL = this.A07;
                C24750yX.A0G(obj, 0);
                C24750yX.A0G(threadKey, 1);
                C24750yX.A0G(fbUserSession, 2);
                C24750yX.A0G(context, 3);
                C24750yX.A0G(obj2, 4);
                C24750yX.A0G(c146906tL, 5);
                c146906tL.A00 = obj;
                new C5T7(fbUserSession, context).A00(threadKey);
                return;
            }
        }
        if (composerEvent instanceof CtaClickEvent) {
            A00(c137236bs);
            CtaClickEvent ctaClickEvent = (CtaClickEvent) composerEvent;
            FbUserSession fbUserSession2 = this.A05;
            C0X0 c0x0 = this.A04;
            ThreadKey threadKey2 = this.A06;
            C60X c60xA00 = C146906tL.A00(this.A07, c137236bs);
            C18Q.A0J(1, ctaClickEvent, fbUserSession2, c0x0, threadKey2);
            if (c60xA00 == null || InterfaceC1519178w.A00(ctaClickEvent) != C6FS.A21) {
                return;
            }
            FNA fna = FNA.A0U;
            C271918d c271918dA00 = C271918d.A00(101073);
            C271918d c271918dA002 = C271918d.A00(100604);
            ImmutableList immutableList = c60xA00.A04;
            C24750yX.A0C(immutableList);
            C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0V(immutableList);
            if (c5w0 != null) {
                String str = c5w0.A06;
                C24750yX.A0C(str);
                Long lA0g = AbstractC18180ln.A0g(str);
                if (lA0g != null) {
                    long jLongValue = lA0g.longValue();
                    String str2 = c5w0.A07;
                    C24750yX.A0C(str2);
                    UserKey userKey = c5w0.A03;
                    if (userKey != null) {
                        Capabilities capabilities2 = c5w0.A04;
                        if (capabilities2 != null) {
                            boolean z = capabilities2.A00(66);
                            RestrictUserBottomSheetUserModel restrictUserBottomSheetUserModel = new RestrictUserBottomSheetUserModel(null, userKey, str2, Long.parseLong(str), z);
                            c271918dA00.get();
                            if (C180958fI.A01()) {
                                new C27551CxK(c137236bs.A00, fbUserSession2, threadKey2, fna, ((GBl) c271918dA002.get()).A01(fbUserSession2, threadKey2), null, restrictUserBottomSheetUserModel, null).A00(c0x0, null);
                                return;
                            }
                        }
                    }
                    ((GLK) C1C7.A02(null, fbUserSession2, 100639)).A03(new C31761EsB(fna.A01(), null, threadKey2, 0 == true ? 1 : 0, str2, 112, jLongValue));
                }
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00(c137236bs);
    }
}
