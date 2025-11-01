package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.emoji.composerwithtext.EmojiPickerBottomSheet;
import com.facebook.messaging.magicwords.creation.longclick.MagicWordsLongClickBottomSheet;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B53 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "MagicWordsCreationFragment";
    public Dialog A00;
    public Dialog A01;
    public FbUserSession A02;
    public LithoView A03;
    public MagicWordsViewData A04;
    public C93784aG A05;
    public InterfaceC875145m A06;
    public boolean A07;
    public final DM8 A0F = new DM8(this);
    public final C26916Clf A0G = new C26916Clf(this);
    public final C26915Cle A0E = new C26915Cle(this);
    public final C26917Clg A0H = new C26917Clg(this);
    public final InterfaceC36401HRb A0I = C28261DSh.A00(this, 161);
    public final C273418w A08 = AbstractC22354AkF.A0V(this);
    public final C273418w A0C = C273318u.A00(771);
    public final C273418w A09 = AbstractC22354AkF.A0D();
    public final C273418w A0A = C27791Ba.A01(this, 131209);
    public final C273418w A0B = C273318u.A00(69163);
    public final C57162hE A0D = AbstractC22352AkD.A0Q();

    public static final void A01(C41681s6 c41681s6, C26916Clf c26916Clf, MigColorScheme migColorScheme, InterfaceC77103i2 interfaceC77103i2, ImmutableList.Builder builder, Collection collection, int i) {
        if (collection.isEmpty()) {
            return;
        }
        C27789D4g c27789D4g = new C27789D4g();
        c27789D4g.A00 = i;
        c27789D4g.A06 = c41681s6.A0P(i);
        c27789D4g.A03 = migColorScheme;
        builder.add((Object) c27789D4g.A01());
        Context context = c41681s6.A0C;
        int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 24.0f);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            MagicWord magicWord = (MagicWord) it.next();
            Drawable drawableAlc = interfaceC77103i2.Alc(magicWord.A02, iA04);
            if (drawableAlc != null) {
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                String str = magicWord.A03;
                c1083656wA0c.A00 = str.hashCode();
                C5DG c5dgA01 = AbstractC113435Tt.A01(AbstractC165627oS.A0x().BjF(context.getResources().getDimensionPixelSize(C2IH.A07.textSizeResId), str), 3);
                if (c5dgA01 == null) {
                    throw AnonymousClass001.A0O();
                }
                c1083656wA0c.A03(c5dgA01);
                c1083656wA0c.A03 = C27592CyD.A00(drawableAlc, null, c41681s6.A0P(2132025025), 0, migColorScheme.BCJ());
                c1083656wA0c.A05 = new DRW(c26916Clf, magicWord, 1);
                c1083656wA0c.A05(migColorScheme);
                AbstractC22354AkF.A1V(c1083656wA0c, builder);
            }
        }
    }

    public static final void A02(B53 b53) {
        InterfaceC875145m interfaceC875145m = b53.A06;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            View view = b53.mView;
            ((InputMethodManager) C273418w.A0D(b53.A0A)).hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
            InterfaceC875145m interfaceC875145m2 = b53.A06;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh("magic_words_fragment_tag");
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    public static final void A03(B53 b53) {
        ImmutableList immutableListBuild;
        Map map;
        LithoView lithoView = b53.A03;
        String str = "lithoView";
        if (lithoView != null) {
            FbUserSession fbUserSession = b53.A02;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                MagicWordsViewData magicWordsViewData = b53.A04;
                if (magicWordsViewData == null) {
                    str = "magicWordsViewData";
                } else {
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b53.A08);
                    LithoView lithoView2 = b53.A03;
                    if (lithoView2 != null) {
                        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(lithoView2);
                        DM8 dm8 = b53.A0F;
                        InterfaceC36401HRb interfaceC36401HRb = b53.A0I;
                        C26916Clf c26916Clf = b53.A0G;
                        C26917Clg c26917Clg = b53.A0H;
                        C0X0 c0x0A0C = AbstractC22355AkG.A0C(b53);
                        InterfaceC77103i2 interfaceC77103i2A0y = AbstractC165627oS.A0y(b53.A09);
                        C57162hE c57162hE = b53.A0D;
                        boolean z = b53.A07;
                        C24750yX.A0G(migColorSchemeA0o, 3);
                        AbstractC93764aE.A14(dm8, interfaceC36401HRb, c26916Clf);
                        C24750yX.A0G(c26917Clg, 8);
                        AbstractC165617oR.A1V(interfaceC77103i2A0y, 10, c57162hE);
                        CSS css = (CSS) magicWordsViewData.A05.getValue();
                        int i = css != null ? css.A00 : 0;
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        CSS css2 = (CSS) magicWordsViewData.A05.getValue();
                        if (css2 != null && (map = css2.A01) != null) {
                            linkedHashMapA10.putAll(map);
                        }
                        Iterator itA0z = C18N.A0z(magicWordsViewData.A0L);
                        while (itA0z.hasNext()) {
                            MagicWord magicWord = (MagicWord) C18N.A0o(itA0z);
                            String str2 = magicWord.A03;
                            C24750yX.A0C(str2);
                            String strA04 = C24750yX.A04(str2);
                            MagicWord magicWord2 = (MagicWord) linkedHashMapA10.get(strA04);
                            if (magicWord2 != null && AbstractC26436CdR.A00(magicWord, magicWord2)) {
                                linkedHashMapA10.remove(strA04);
                            }
                        }
                        linkedHashMapA10.putAll(magicWordsViewData.A0M);
                        Collection collectionValues = linkedHashMapA10.values();
                        C24750yX.A0C(collectionValues);
                        if (collectionValues.isEmpty()) {
                            immutableListBuild = ImmutableList.m410of();
                        } else {
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (Object obj : collectionValues) {
                                if (((MagicWord) obj).A00 == 3) {
                                    arrayListA0t.add(obj);
                                }
                            }
                            A01(c41681s6A0O, c26916Clf, migColorSchemeA0o, interfaceC77103i2A0y, builderA0x, arrayListA0t, 2132025041);
                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                            for (Object obj2 : collectionValues) {
                                if (((MagicWord) obj2).A00 == 0) {
                                    arrayListA0t2.add(obj2);
                                }
                            }
                            A01(c41681s6A0O, c26916Clf, migColorSchemeA0o, interfaceC77103i2A0y, builderA0x, arrayListA0t2, 2132025023);
                            int i2 = D9Y.A00;
                            int i3 = D9Y.A01;
                            LightColorScheme.A00();
                            SpannableString spannableStringA00 = AbstractC26435CdQ.A00(C41681s6.A00(c41681s6A0O), migColorSchemeA0o, 2132025037);
                            C24750yX.A0G(spannableStringA00, 0);
                            builderA0x.add((Object) D9Y.A00(C29V.A0B, C29T.A04, migColorSchemeA0o, spannableStringA00, i3, i2, i3, 1322466006L, false));
                            immutableListBuild = builderA0x.build();
                        }
                        C24750yX.A0C(immutableListBuild);
                        Emoji emoji = magicWordsViewData.A0I;
                        CharSequence charSequence = magicWordsViewData.A0J;
                        C29Y c29y = C29X.A02;
                        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 100.0f, 0);
                        C24843BmK c24843BmK = new C24843BmK();
                        c24843BmK.A02 = fbUserSession;
                        c24843BmK.A07 = migColorSchemeA0o;
                        c24843BmK.A00 = i;
                        c24843BmK.A0A = immutableListBuild;
                        c24843BmK.A09 = emoji;
                        c24843BmK.A0B = charSequence;
                        c24843BmK.A0C = weakReferenceA1C;
                        c24843BmK.A01 = c0x0A0C;
                        c24843BmK.A05 = dm8;
                        c24843BmK.A08 = interfaceC36401HRb;
                        c24843BmK.A06 = c26917Clg;
                        c24843BmK.A0D = z;
                        c24843BmK.A03 = c57162hE;
                        c24843BmK.A04 = c29xA0S;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC138016dJ.A00(c24843BmK, c57162hE);
                        lithoView.A11(c24843BmK);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(B53 b53) {
        Dialog dialogA0L;
        Map map;
        CharSequence charSequence;
        Context context = b53.getContext();
        if (context != null) {
            MagicWordsViewData magicWordsViewData = b53.A04;
            String str = "magicWordsViewData";
            if (magicWordsViewData != null) {
                if (magicWordsViewData.A0I != null || ((charSequence = magicWordsViewData.A0J) != null && charSequence.length() != 0)) {
                    MagicWordsViewData magicWordsViewData2 = b53.A04;
                    if (magicWordsViewData2 != null) {
                        if (AbstractC26434CdP.A00(AbstractC165627oS.A0y(magicWordsViewData2.A09), magicWordsViewData2.A0J, AnonymousClass001.A1S(magicWordsViewData2.A0I)) != 2) {
                            dialogA0L = b53.A00;
                            if (dialogA0L == null) {
                                if (b53.A05 != null) {
                                    C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, b53.A08);
                                    c23061AwOA0U.A0M(2132025033);
                                    c23061AwOA0U.A05(2132025032);
                                    DDF.A04(c23061AwOA0U, b53, 103, 2132025030);
                                    c23061AwOA0U.A0C(null, 2132025029);
                                    dialogA0L = c23061AwOA0U.A0L();
                                    b53.A00 = dialogA0L;
                                }
                                str = "alertDialogFactory";
                            }
                            if (dialogA0L == null) {
                                str = "discardAlertDialog";
                            }
                            dialogA0L.show();
                            return true;
                        }
                        CSS css = (CSS) magicWordsViewData2.A05.getValue();
                        if (css != null && (map = css.A01) != null) {
                            CharSequence charSequence2 = magicWordsViewData2.A0J;
                            if (charSequence2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            if (map.get(C24750yX.A04(charSequence2.toString())) == null) {
                            }
                        }
                        dialogA0L = b53.A01;
                        if (dialogA0L == null) {
                            if (b53.A05 != null) {
                                C23061AwO c23061AwOA0U2 = AbstractC22361AkM.A0U(context, b53.A08);
                                c23061AwOA0U2.A0M(2132025035);
                                c23061AwOA0U2.A05(2132025034);
                                DDF.A04(c23061AwOA0U2, b53, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 2132025031);
                                DDF.A03(c23061AwOA0U2, b53, 105, 2132025030);
                                c23061AwOA0U2.A0C(null, 2132025029);
                                dialogA0L = c23061AwOA0U2.A0L();
                                b53.A01 = dialogA0L;
                            }
                            str = "alertDialogFactory";
                        }
                        if (dialogA0L == null) {
                            str = "saveAlertDialog";
                        }
                        dialogA0L.show();
                        return true;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        return false;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1G() {
        super.A1G();
        MagicWordsViewData magicWordsViewData = this.A04;
        if (magicWordsViewData == null) {
            C24750yX.A0O("magicWordsViewData");
            throw C0RU.createAndThrow();
        }
        magicWordsViewData.A03();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C18P.A0L(this);
        this.A05 = AbstractC22358AkJ.A0l();
        Bundle bundle2 = this.mArguments;
        this.A07 = bundle2 != null ? AbstractC165627oS.A1V(bundle2.getBoolean("hide_title_bar") ? 1 : 0) : false;
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        return A04(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (fragment instanceof MagicWordsLongClickBottomSheet) {
            C26915Cle c26915Cle = this.A0E;
            C24750yX.A0G(c26915Cle, 0);
            ((MagicWordsLongClickBottomSheet) fragment).A00 = c26915Cle;
        } else if (fragment instanceof EmojiPickerBottomSheet) {
            ((EmojiPickerBottomSheet) fragment).A00 = new DMC(fragment, this, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(82029673);
        C24750yX.A0G(layoutInflater, 0);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            ((C93774aF) AbstractC272018e.A05(49152)).A02(window, AbstractC165627oS.A0o(this.A08));
        }
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e03bb, false);
        C0DX.A08(-1166170362, iA02);
        return viewA0F;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        MagicWordsViewData magicWordsViewData = this.A04;
        if (magicWordsViewData != null) {
            bundle.putParcelableArrayList("added_words_key", AnonymousClass001.A0v(magicWordsViewData.A0M.values()));
            MagicWordsViewData magicWordsViewData2 = this.A04;
            if (magicWordsViewData2 != null) {
                bundle.putParcelableArrayList("removed_words_key", AnonymousClass001.A0v(magicWordsViewData2.A0L));
                MagicWordsViewData magicWordsViewData3 = this.A04;
                if (magicWordsViewData3 != null) {
                    bundle.putParcelable("emoji_key", magicWordsViewData3.A0I);
                    MagicWordsViewData magicWordsViewData4 = this.A04;
                    if (magicWordsViewData4 != null) {
                        bundle.putCharSequence("input_text_key", magicWordsViewData4.A0J);
                        MagicWordsViewData magicWordsViewData5 = this.A04;
                        if (magicWordsViewData5 != null) {
                            bundle.putBoolean("draft_in_progress_key", magicWordsViewData5.A0O);
                            MagicWordsViewData magicWordsViewData6 = this.A04;
                            if (magicWordsViewData6 != null) {
                                bundle.putInt("suggestion_composer_state_key", magicWordsViewData6.A00);
                                return;
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O("magicWordsViewData");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x009f  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Emoji basicEmoji;
        CharSequence charSequence;
        int i;
        MagicWordsViewData magicWordsViewData;
        boolean z = false;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A03 = (LithoView) view.requireViewById(R.id._name_removed__res_0x7f0b0c98);
        this.A06 = AbstractC44921yC.A00(view);
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            window.setSoftInputMode(16);
        } else {
            View rootView = view.getRootView();
            Context context = getContext();
            ViewManager viewManager = (ViewManager) (context != null ? context.getSystemService("window") : null);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) rootView.getLayoutParams();
            if (viewManager != null && layoutParams != null) {
                layoutParams.softInputMode = 16;
                viewManager.updateViewLayout(rootView, layoutParams);
            }
        }
        ((InputMethodManager) C273418w.A0D(this.A0A)).hideSoftInputFromWindow(view.getWindowToken(), 0);
        HTL htl = (HTL) C273418w.A0D(this.A0C);
        Context contextRequireContext = requireContext();
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundle2);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            MagicWordsViewData magicWordsViewDataA0O = htl.A0O(contextRequireContext, fbUserSession, threadKeyA0T);
            this.A04 = magicWordsViewDataA0O;
            str = "magicWordsViewData";
            if (bundle == null) {
                Bundle bundle3 = this.mArguments;
                if (bundle3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MagicWord magicWord = (MagicWord) bundle3.getParcelable("prefilled_magic_word_key");
                if (magicWord != null) {
                    charSequence = magicWord.A03;
                    C24750yX.A0C(charSequence);
                    String str2 = magicWord.A02;
                    C24750yX.A0C(str2);
                    basicEmoji = new BasicEmoji(str2);
                    magicWordsViewDataA0O = this.A04;
                    if (magicWordsViewDataA0O != null) {
                        i = 0;
                        magicWordsViewDataA0O.A0M.clear();
                        magicWordsViewDataA0O.A0L.clear();
                    }
                } else {
                    magicWordsViewData = this.A04;
                    if (magicWordsViewData != null) {
                        DGL.A00(this, magicWordsViewData.A05, new C22554AnZ(this, 16), 85);
                        LithoView lithoView = this.A03;
                        if (lithoView != null) {
                            lithoView.setImportantForAccessibility(2);
                            return;
                        }
                        str = "lithoView";
                    }
                }
            } else {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("added_words_key");
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("removed_words_key");
                basicEmoji = (Emoji) bundle.getParcelable("emoji_key");
                charSequence = bundle.getCharSequence("input_text_key");
                z = bundle.getBoolean("draft_in_progress_key");
                i = bundle.getInt("suggestion_composer_state_key");
                LinkedHashMap linkedHashMap = magicWordsViewDataA0O.A0M;
                linkedHashMap.clear();
                if (parcelableArrayList != null) {
                    Iterator itA0z = C18N.A0z(parcelableArrayList);
                    while (itA0z.hasNext()) {
                        MagicWord magicWord2 = (MagicWord) C18N.A0o(itA0z);
                        String str3 = magicWord2.A03;
                        C24750yX.A0C(str3);
                        linkedHashMap.put(C24750yX.A04(str3), magicWord2);
                    }
                }
                HashSet hashSet = magicWordsViewDataA0O.A0L;
                hashSet.clear();
                if (parcelableArrayList2 != null) {
                    hashSet.addAll(parcelableArrayList2);
                }
            }
            magicWordsViewDataA0O.A0I = basicEmoji;
            magicWordsViewDataA0O.A0J = charSequence;
            magicWordsViewDataA0O.A0O = z;
            magicWordsViewDataA0O.A00 = i;
            magicWordsViewData = this.A04;
            if (magicWordsViewData != null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
