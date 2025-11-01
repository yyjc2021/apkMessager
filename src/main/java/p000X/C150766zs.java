package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.externalmedia.events.LaunchExternalMediaPickerEvent;
import com.facebook.xapp.messaging.composer.fragment.event.OnAttachFragmentEvent;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150766zs implements InterfaceC164527mK {
    public C0M4 A00;
    public C0M4 A01;
    public HashSet A02;
    public boolean A03;
    public final int A04;
    public final Fragment A05;
    public final ThreadKey A06;
    public final C113775Vj A07;
    public final C149666y5 A08;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.6y5] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Integer, java.lang.Number] */
    public C150766zs(C150756zr c150756zr) {
        Fragment fragment = c150756zr.A01;
        Fragment fragment2 = fragment;
        if (fragment != null) {
            this.A05 = fragment;
            ?? r0 = c150756zr.A04;
            fragment2 = r0;
            if (r0 != 0) {
                this.A08 = r0;
                ?? r02 = c150756zr.A02;
                fragment2 = r02;
                if (r02 != 0) {
                    this.A06 = r02;
                    ?? ValueOf = Integer.valueOf(c150756zr.A00);
                    fragment2 = ValueOf;
                    if (ValueOf != 0) {
                        this.A04 = ValueOf.intValue();
                        this.A07 = c150756zr.A03;
                        this.A02 = null;
                        return;
                    }
                }
            }
        }
        Preconditions.checkNotNull(fragment2);
        throw C0RU.createAndThrow();
    }

    @NeverInline
    private void A00(C137236bs c137236bs) {
        if (this.A03) {
            return;
        }
        Context context = c137236bs.A00;
        this.A00 = new C271918d(context, 69434);
        this.A01 = new C271918d(context, 68504);
        this.A03 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(OnAttachFragmentEvent.class, ActivityResultEvent.class, LaunchExternalMediaPickerEvent.class));
        this.A02 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "LaunchExternalMediaPickerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        Intent intent;
        if (composerEvent instanceof LaunchExternalMediaPickerEvent) {
            A00(c137236bs);
            LaunchExternalMediaPickerEvent launchExternalMediaPickerEvent = (LaunchExternalMediaPickerEvent) composerEvent;
            Fragment fragment = this.A05;
            C18P.A1I(launchExternalMediaPickerEvent, fragment);
            ((C06I) C272118f.A01(3)).A01().A0D(launchExternalMediaPickerEvent.A00, fragment, 1112);
            return;
        }
        if (!(composerEvent instanceof OnAttachFragmentEvent)) {
            if (composerEvent instanceof ActivityResultEvent) {
                A00(c137236bs);
                ActivityResultEvent activityResultEvent = (ActivityResultEvent) composerEvent;
                ThreadKey threadKey = this.A06;
                Fragment fragment2 = this.A05;
                C24750yX.A0I(c137236bs, activityResultEvent);
                C18O.A1L(threadKey, 2, fragment2);
                if (activityResultEvent.A00 == 1112 && activityResultEvent.A01 == -1 && (intent = activityResultEvent.A02) != null) {
                    Integer num = C0RG.A00;
                    AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22561Ang(threadKey, intent, fragment2, c137236bs, (InterfaceC09350Kg) null, 46), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 2);
                    return;
                }
                return;
            }
            return;
        }
        A00(c137236bs);
        C8AN c8an = (C8AN) this.A00.get();
        C8AO c8ao = (C8AO) this.A01.get();
        OnAttachFragmentEvent onAttachFragmentEvent = (OnAttachFragmentEvent) composerEvent;
        C149666y5 c149666y5 = this.A08;
        C113775Vj c113775Vj = this.A07;
        ThreadKey threadKey2 = this.A06;
        int i = this.A04;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c8an, 1);
        C24750yX.A0G(c8ao, 2);
        C24750yX.A0G(onAttachFragmentEvent, 3);
        C24750yX.A0G(c149666y5, 4);
        C24750yX.A0G(threadKey2, 6);
        Fragment fragment3 = onAttachFragmentEvent.A00;
        if (fragment3 instanceof MontageComposerFragment) {
            ((MontageComposerFragment) fragment3).A07 = new ACL(fragment3, AbstractC93754aD.A0M(c137236bs.A00), c113775Vj, c137236bs, c149666y5, c8ao, c8an, i);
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
