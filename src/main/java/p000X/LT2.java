package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.resources.p103ui.FbEditText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class LT2 extends C62082rd {
    public static final String __redex_internal_original_name = "EndedCallSurveyFeedbackFragment";
    public int A00;
    public LayoutInflater A01;
    public View A02;
    public View A03;
    public View A04;
    public C47776Mo0 A05;
    public MigColorScheme A06;
    public FbEditText A07;
    public InterfaceC22204Ahd A08;
    public String A09;
    public String A0A;
    public String A0B;
    public boolean A0C;
    public final C273418w A0D = C27791Ba.A01(this, 131209);
    public final C273418w A0E = C273518x.A00(16710);
    public final List A0F = AnonymousClass001.A0t();
    public final List A0I = AnonymousClass001.A0t();
    public final List A0G = AnonymousClass001.A0t();
    public final List A0H = AnonymousClass001.A0t();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final View A01(LT2 lt2, String str, String str2, boolean z) {
        String str3;
        int i;
        LayoutInflater layoutInflater = lt2.A01;
        TextView textViewA0D = null;
        if (layoutInflater == null) {
            str3 = "layoutInflater";
        } else {
            View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0549, (ViewGroup) null);
            if (viewInflate != null && (textViewA0D = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b1009)) != null) {
                textViewA0D.setText(str);
            }
            str3 = "migColorScheme";
            if (textViewA0D == null) {
                if (viewInflate != null) {
                    MigColorScheme migColorScheme = lt2.A06;
                    if (migColorScheme != null) {
                        viewInflate.setBackgroundColor(migColorScheme.BCJ());
                    }
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins(10, 0, 10, 0);
                if (viewInflate != null) {
                    viewInflate.setLayoutParams(layoutParams);
                }
                if (z) {
                    C22819AsD c22819AsD = new C22819AsD(lt2, 45);
                    if (textViewA0D != null) {
                        C0AH.A0B(textViewA0D, new C37405Hpx(str2, c22819AsD, 0));
                    }
                    if (viewInflate != null) {
                        i = 2;
                        viewInflate.setOnClickListener(new ViewOnClickListenerC48819NbW(viewInflate, lt2, str2, i));
                    }
                } else {
                    C22819AsD c22819AsD2 = new C22819AsD(lt2, 44);
                    if (textViewA0D != null) {
                        C0AH.A0B(textViewA0D, new C37405Hpx(str2, c22819AsD2, 0));
                    }
                    if (viewInflate != null) {
                        i = 1;
                        viewInflate.setOnClickListener(new ViewOnClickListenerC48819NbW(viewInflate, lt2, str2, i));
                    }
                }
                return viewInflate;
            }
            MigColorScheme migColorScheme2 = lt2.A06;
            if (migColorScheme2 != null) {
                AbstractC22355AkG.A16(textViewA0D, migColorScheme2);
                if (viewInflate != null) {
                }
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                layoutParams2.setMargins(10, 0, 10, 0);
                if (viewInflate != null) {
                }
                if (z) {
                }
                return viewInflate;
            }
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }

    public static final void A02(LT2 lt2) {
        View view = lt2.A04;
        if (view != null) {
            TextView textViewA0C = ECI.A0C(view, R.id._name_removed__res_0x7f0b02bc);
            textViewA0C.setClickable(false);
            textViewA0C.setEnabled(false);
            textViewA0C.setBackgroundResource(C01903.send_feedback_button_background);
            MigColorScheme migColorScheme = lt2.A06;
            if (migColorScheme == null) {
                C24750yX.A0O("migColorScheme");
                throw C0RU.createAndThrow();
            }
            textViewA0C.setTextColor(migColorScheme.Ak8());
            view.requireViewById(R.id._name_removed__res_0x7f0b100a).setVisibility(8);
            view.requireViewById(R.id._name_removed__res_0x7f0b1692).setVisibility(8);
            view.requireViewById(R.id._name_removed__res_0x7f0b12a4).setVisibility(8);
            lt2.A07 = (FbEditText) view.requireViewById(R.id._name_removed__res_0x7f0b0900);
        }
    }

    public static final void A03(LT2 lt2) {
        TextView textViewA0D;
        View view = lt2.A04;
        if (view == null || (textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b02bc)) == null) {
            return;
        }
        textViewA0D.setClickable(true);
        textViewA0D.setEnabled(true);
        MigColorScheme migColorScheme = lt2.A06;
        if (migColorScheme == null) {
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
        textViewA0D.setTextColor(migColorScheme.BOd());
        textViewA0D.setBackgroundResource(C01903.send_feedback_button_selected);
        ViewOnClickListenerC48818NbV.A01(textViewA0D, lt2, 105);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A06 = AbstractC22361AkM.A0V(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A08 = AbstractC26573Cfw.A00(context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        Resources resources;
        int iA02 = C0DX.A02(843188580);
        C24750yX.A0G(layoutInflater, 0);
        this.A01 = layoutInflater;
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e024c, viewGroup, false);
        this.A04 = viewInflate;
        if (viewInflate != null) {
            TextView textViewA0D = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b15f5);
            textViewA0D.setAccessibilityHeading(true);
            viewInflate.findViewById(R.id._name_removed__res_0x7f0b15f2).setImportantForAccessibility(2);
            viewInflate.findViewById(R.id._name_removed__res_0x7f0b15f3).setImportantForAccessibility(2);
            MigColorScheme migColorScheme = this.A06;
            if (migColorScheme != null) {
                AbstractC22355AkG.A16(textViewA0D, migColorScheme);
                TextView textViewA0D2 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b15f4);
                MigColorScheme migColorScheme2 = this.A06;
                if (migColorScheme2 != null) {
                    AbstractC22355AkG.A16(textViewA0D2, migColorScheme2);
                    TextView textViewA0D3 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b1692);
                    MigColorScheme migColorScheme3 = this.A06;
                    if (migColorScheme3 != null) {
                        AbstractC22355AkG.A16(textViewA0D3, migColorScheme3);
                        View view = this.A04;
                        if (view != null) {
                            C45761zk c45761zk = (C45761zk) C273418w.A0D(this.A0E);
                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2J;
                            MigColorScheme migColorScheme4 = this.A06;
                            String string = null;
                            if (migColorScheme4 != null) {
                                Drawable drawableA0A = c45761zk.A0A(enumC34131dQ, migColorScheme4.B7P());
                                ImageView imageViewA0k = AbstractC36435HSq.A0k(view, R.id._name_removed__res_0x7f0b0483);
                                imageViewA0k.setImageDrawable(drawableA0A);
                                Context context = getContext();
                                if (context != null && (resources = context.getResources()) != null) {
                                    string = resources.getString(2132020112);
                                }
                                imageViewA0k.setContentDescription(string);
                                ViewOnClickListenerC48818NbV.A01(imageViewA0k, this, EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1);
                            }
                        }
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        View view2 = this.A04;
                        if (view2 != null) {
                            View viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b100a);
                            C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                            ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
                            arrayListA0t.add(A01(this, AbstractC22354AkF.A0x(this, 2132032402), "audio_issue", true));
                            if (this.A0C) {
                                arrayListA0t.add(A01(this, AbstractC22354AkF.A0x(this, 2132032425), "video_issue", true));
                                Collections.shuffle(arrayListA0t);
                            }
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                View view3 = (View) it.next();
                                if (viewGroup2 != null) {
                                    viewGroup2.addView(view3);
                                }
                            }
                            if (viewGroup2 != null) {
                                viewGroup2.addView(A01(this, AbstractC22354AkF.A0x(this, 2132032418), "other_issue", true));
                            }
                        }
                    }
                }
            }
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
        View view4 = this.A04;
        C0DX.A08(-1719230110, iA02);
        return view4;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(997731470);
        this.A02 = null;
        this.A04 = null;
        this.A03 = null;
        this.A07 = null;
        super.onDestroyView();
        C0DX.A08(1908448450, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewFindViewById;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = this.A04;
        if (view2 == null || (viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b15f1)) == null) {
            return;
        }
        MigColorScheme migColorScheme = this.A06;
        if (migColorScheme == null) {
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
        viewFindViewById.setBackgroundColor(migColorScheme.BHB());
    }
}
