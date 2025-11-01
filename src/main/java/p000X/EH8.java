package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageNoteBucketPreview;
import com.facebook.messaging.montage.model.MontageSelfPogIGCrossPostBucketPreview;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public abstract class EH8 extends C0X5 {
    public final C0X0 A04;
    public final ArrayList A05 = AnonymousClass001.A0t();
    public ArrayList A03 = AnonymousClass001.A0t();
    public C0A7 A01 = null;
    public C0AF A00 = new C0AF();
    public Fragment A02 = null;

    public EH8(C0X0 c0x0) {
        this.A04 = c0x0;
    }

    public static void A00(ArrayList arrayList, int i) {
        while (arrayList.size() <= i) {
            arrayList.add(null);
        }
    }

    @Override // p000X.C0X5
    public Parcelable A05() {
        Bundle bundleA0G;
        if (this.A03.size() > 0) {
            bundleA0G = C18N.A0G();
            ArrayList arrayList = this.A03;
            Fragment.SavedState[] savedStateArr = new Fragment.SavedState[arrayList.size()];
            arrayList.toArray(savedStateArr);
            bundleA0G.putParcelableArray("states", savedStateArr);
        } else {
            bundleA0G = null;
        }
        int i = 0;
        while (true) {
            C0AF c0af = this.A00;
            if (i >= c0af.A00()) {
                return bundleA0G;
            }
            Fragment fragment = (Fragment) AbstractC07690Bw.A00(c0af, i);
            if (fragment != null && fragment.isAdded()) {
                if (bundleA0G == null) {
                    bundleA0G = C18N.A0G();
                }
                this.A04.A0z(bundleA0G, fragment, AbstractC10760Rg.A0V("f", i));
            }
            i++;
        }
    }

    @Override // p000X.C0X5
    public void A06() {
        C0AF c0af = new C0AF(A0D());
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        A00(arrayListA0t, A0D());
        A00(this.A03, A0D());
        int i = 0;
        while (true) {
            C0AF c0af2 = this.A00;
            if (i >= c0af2.A00()) {
                this.A00 = c0af;
                this.A03 = arrayListA0t;
                super.A06();
                return;
            }
            int iA02 = c0af2.A02(i);
            Object objA05 = c0af2.A05(i);
            int iA0E = A0E(objA05);
            Object obj = this.A03.get(i);
            if (iA0E != -2) {
                if (iA0E >= 0) {
                    iA02 = iA0E;
                }
                c0af.A08(iA02, objA05);
                arrayListA0t.set(iA02, obj);
            } else {
                arrayListA0t.set(i, null);
            }
            i++;
        }
    }

    @Override // p000X.C0X5
    public void A09(Parcelable parcelable, ClassLoader classLoader) throws NumberFormatException {
        if ((this instanceof EH7) || parcelable == null) {
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        bundle.setClassLoader(classLoader);
        this.A00.A06();
        Parcelable[] parcelableArray = bundle.getParcelableArray("states");
        ArrayList arrayList = this.A03;
        arrayList.clear();
        if (parcelableArray != null) {
            A00(arrayList, parcelableArray.length);
            for (Parcelable parcelable2 : parcelableArray) {
                arrayList.add(parcelable2);
            }
        }
        Iterator itA0z = AnonymousClass001.A0z(bundle);
        while (itA0z.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0z);
            if (strA0h.startsWith("f")) {
                int i = Integer.parseInt(strA0h.substring(1));
                Fragment fragmentA0Y = this.A04.A0Y(bundle, strA0h);
                if (fragmentA0Y != null) {
                    fragmentA0Y.setMenuVisibility(false);
                    fragmentA0Y.setUserVisibleHint(false);
                    this.A00.A08(i, fragmentA0Y);
                } else {
                    Log.w("FSPA", AbstractC10760Rg.A0Z("Bad fragment at key ", strA0h));
                }
            }
        }
    }

    @Override // p000X.C0X5
    public void A0A(ViewGroup viewGroup) {
        C0A7 c0a7 = this.A01;
        if (c0a7 != null) {
            c0a7.A07();
            this.A01 = null;
            C0X0 c0x0 = this.A04;
            if (c0x0.A0B || C0A8.A00(c0x0)) {
                return;
            }
            c0x0.A0s();
        }
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        Fragment.SavedState savedState;
        Object objA00;
        C0AF c0af = this.A00;
        if (c0af.A00() > i && (objA00 = AbstractC07690Bw.A00(c0af, i)) != null) {
            return objA00;
        }
        if (this.A01 == null) {
            this.A01 = ECF.A0F(this.A04);
        }
        Fragment fragmentA0J = A0J(i);
        ArrayList arrayList = this.A05;
        A00(arrayList, i + 1);
        if (this.A03.size() > i && TextUtils.equals(null, (String) arrayList.get(i)) && (savedState = (Fragment.SavedState) this.A03.get(i)) != null) {
            fragmentA0J.setInitialSavedState(savedState);
        }
        if (fragmentA0J != this.A02) {
            fragmentA0J.setMenuVisibility(false);
            fragmentA0J.setUserVisibleHint(false);
        }
        this.A00.A08(i, fragmentA0J);
        this.A01.A0S(fragmentA0J, null, viewGroup.getId());
        return fragmentA0J;
    }

    @Override // p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.A02;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                fragment2.setUserVisibleHint(false);
            }
            if (fragment != null) {
                fragment.setMenuVisibility(true);
                fragment.setUserVisibleHint(true);
            }
            this.A02 = fragment;
        }
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        Fragment fragment = (Fragment) obj;
        if (this.A01 == null) {
            this.A01 = ECF.A0F(this.A04);
        }
        if (A0E(obj) >= 0) {
            i = A0E(obj);
        }
        ArrayList arrayList = this.A03;
        int i2 = i + 1;
        A00(arrayList, i2);
        ArrayList arrayList2 = this.A05;
        A00(arrayList2, i2);
        arrayList.set(i, this.A04.A0V(fragment));
        arrayList2.set(i, fragment.mTag);
        this.A00.A07(i);
        this.A01.A0L(fragment);
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        return ((Fragment) obj).mView == view;
    }

    public Fragment A0J(int i) {
        Parcelable parcelable;
        Fragment egj;
        Bundle bundleA0G;
        String str;
        EnumC143056mU enumC143056mU;
        Fragment ew9;
        Bundle bundleA0G2;
        String strA00;
        if (this instanceof EH7) {
            EH7 eh7 = (EH7) this;
            int i2 = i - eh7.A02;
            C30291EGv c30291EGv = eh7.A04;
            boolean zA1P = AnonymousClass001.A1P(c30291EGv.A04() - 1, i);
            Preconditions.checkElementIndex(i, c30291EGv.A04());
            C30294EGz c30294EGzA07 = c30291EGv.A07(i);
            Preconditions.checkNotNull(c30294EGzA07);
            int i3 = c30294EGzA07.A00;
            switch (i3) {
                case 1:
                    MontageBucket montageBucket = c30294EGzA07.A03;
                    int i4 = eh7.A01;
                    egj = new EGJ();
                    bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("montage_message_info", montageBucket);
                    bundleA0G.putInt("extra_render_destination", i4);
                    egj.setArguments(bundleA0G);
                    return egj;
                case 2:
                    parcelable = c30294EGzA07.A01;
                    egj = new EWA();
                    bundleA0G = C18N.A0G();
                    str = "single_montage_ad";
                    break;
                case 3:
                case 6:
                default:
                    throw C18O.A0V("Unknown page item mode: ", i3);
                case 4:
                    enumC143056mU = eh7.A03;
                    C24750yX.A0G(enumC143056mU, 0);
                    ew9 = new EW9();
                    bundleA0G2 = C18N.A0G();
                    bundleA0G2.putInt("position_arg", i2);
                    bundleA0G2.putBoolean("is_end_card_arg", zA1P);
                    bundleA0G2.putString("montage_viewer_launch_source_arg", enumC143056mU.toString());
                    ew9.setArguments(bundleA0G2);
                    return ew9;
                case 5:
                    return new F1Y();
                case 7:
                    MontageNoteBucketPreview montageNoteBucketPreview = c30294EGzA07.A04;
                    if (montageNoteBucketPreview == null) {
                        throw AnonymousClass001.A0P("Montage Note Bucket Preview is null");
                    }
                    Note note = montageNoteBucketPreview.A00;
                    User user = montageNoteBucketPreview.A01;
                    EnumC51172Oe enumC51172Oe = montageNoteBucketPreview.A02;
                    NavigationTrigger navigationTriggerA00 = NavigationTrigger.A00(C51R.A8B, eh7.A03.toString());
                    boolean z = montageNoteBucketPreview.A03;
                    C24750yX.A0G(note, 0);
                    C24750yX.A0H(user, 1, enumC51172Oe);
                    C25693C4o c25693C4o = new C25693C4o();
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putParcelable("note", new OpaqueParcelable(note));
                    bundleA0G3.putParcelable("user", new OpaqueParcelable(user));
                    bundleA0G3.putSerializable("tile_badge", enumC51172Oe);
                    bundleA0G3.putParcelable("navigation_trigger", AbstractC08260Ek.A00(navigationTriggerA00));
                    bundleA0G3.putBoolean(AbstractC22351AkC.A00(153), z);
                    bundleA0G3.putInt("relative_position", i + 1);
                    c25693C4o.setArguments(bundleA0G3);
                    return c25693C4o;
                case 8:
                    EnumC143056mU enumC143056mU2 = eh7.A03;
                    switch (enumC143056mU2.ordinal()) {
                        case 0:
                        case 1:
                        case 30:
                            strA00 = "MESSENGER_INBOX_TRAY";
                            break;
                        case 2:
                        case 3:
                            strA00 = "MESSENGER_INBOX_TAB";
                            break;
                        case 4:
                            strA00 = "MESSENGER_CHAT_HEAD";
                            break;
                        case 5:
                            strA00 = "MESSENGER_CHAT_HEAD_STORY_PLAYER";
                            break;
                        case 6:
                        case 22:
                            strA00 = "MESSENGER_THREADVIEW";
                            break;
                        case 7:
                            strA00 = "MESSENGER_THREADVIEW_XMA_REPLY";
                            break;
                        case 8:
                            strA00 = "NOTIF_STORY_PUSH_MESSENGER";
                            break;
                        case 9:
                        case 11:
                        case 12:
                        case 13:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 25:
                        case 27:
                        case 28:
                        default:
                            strA00 = "PYMK_REELS_MIDCARD";
                            break;
                        case 10:
                            strA00 = "MESSENGER_STORIES_TAB";
                            break;
                        case 14:
                            strA00 = "MESSENGER_THREADVIEW_XMA_SHARE";
                            break;
                        case 15:
                            strA00 = "MESSENGER_THREADVIEW_XMA_LINK";
                            break;
                        case 23:
                            strA00 = "MESSENGER_UNIVERSAL_SEARCH_QUERY";
                            break;
                        case 24:
                            strA00 = AbstractC93724aA.A00(773);
                            break;
                        case 26:
                            strA00 = "MESSENGER_HIGHLIGHTS_TAB_TRAY";
                            break;
                        case 29:
                            strA00 = "MESSENGER_HIGHLIGHTS_TAB";
                            break;
                    }
                    EnumC131656Hr enumC131656HrA00 = enumC143056mU2.A00();
                    C25692C4n c25692C4n = new C25692C4n();
                    Bundle bundleA0G4 = C18N.A0G();
                    bundleA0G4.putString(AbstractC22351AkC.A00(674), strA00);
                    bundleA0G4.putLong(AbstractC22351AkC.A00(433), i);
                    if (enumC131656HrA00 != null) {
                        bundleA0G4.putString("entry_point", enumC131656HrA00.mValue);
                    }
                    c25692C4n.setArguments(bundleA0G4);
                    return c25692C4n;
                case 9:
                    MontageBirthdayBucketPreview montageBirthdayBucketPreview = c30294EGzA07.A02;
                    if (montageBirthdayBucketPreview == null) {
                        throw AnonymousClass001.A0P("Montage Birthday Bucket Preview is null");
                    }
                    User user2 = montageBirthdayBucketPreview.A00;
                    String str2 = montageBirthdayBucketPreview.A02;
                    String str3 = montageBirthdayBucketPreview.A01;
                    AbstractC93754aD.A1N(user2, str2, 1);
                    egj = new C25691C4m();
                    bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable(AbstractC22351AkC.A00(642), user2);
                    bundleA0G.putString(AbstractC22351AkC.A00(641), str2);
                    bundleA0G.putString("montage_age", str3);
                    egj.setArguments(bundleA0G);
                    return egj;
                case 10:
                    enumC143056mU = eh7.A03;
                    C24750yX.A0G(enumC143056mU, 0);
                    ew9 = new EW7();
                    bundleA0G2 = C18N.A0G();
                    bundleA0G2.putBoolean("is_end_card_arg", zA1P);
                    bundleA0G2.putString("montage_viewer_launch_source_arg", enumC143056mU.toString());
                    ew9.setArguments(bundleA0G2);
                    return ew9;
                case 11:
                    MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = c30294EGzA07.A05;
                    if (montageSelfPogIGCrossPostBucketPreview == null) {
                        throw AnonymousClass001.A0P("Montage Self Pog IG Cross Post Bucket Preview is null");
                    }
                    EnumC143056mU enumC143056mU3 = eh7.A03;
                    String strA0z = AbstractC22353AkE.A0z(montageSelfPogIGCrossPostBucketPreview.A01);
                    AbstractC93754aD.A1N(enumC143056mU3, strA0z, 1);
                    F1Z f1z = new F1Z();
                    Bundle bundleA0G5 = C18N.A0G();
                    bundleA0G5.putString("montage_viewer_launch_source_arg", enumC143056mU3.toString());
                    bundleA0G5.putString("user_display_name", strA0z);
                    bundleA0G5.putParcelable("montage_self_pog_ig_cross_post_bucket_preview", montageSelfPogIGCrossPostBucketPreview);
                    f1z.setArguments(bundleA0G5);
                    return f1z;
            }
        } else {
            parcelable = ((F1P) this).A01;
            egj = new EGJ();
            bundleA0G = C18N.A0G();
            str = "archived_messages";
        }
        bundleA0G.putParcelable(str, parcelable);
        egj.setArguments(bundleA0G);
        return egj;
    }
}
