package com.facebook.messaging.stella.intents.optinflow;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass523;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C62082rd;
import p000X.ECF;
import p000X.ECK;
import p000X.GaD;
import p000X.ViewOnClickListenerC34481GaB;

/* loaded from: classes7.dex */
public final class OptInFlowSecondFragment extends C62082rd {
    public FbUserSession A00;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1672008575);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0546, viewGroup, false);
        C0DX.A08(-282642146, iA02);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d9  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        ImageView imageView;
        TextView textViewA0D;
        TextView textViewA0D2;
        int i2;
        TextView textViewA0D3;
        TextView textViewA0D4;
        String strA0f;
        int i3;
        int i4;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        String stringExtra = null;
        Intent intent = activity != null ? activity.getIntent() : null;
        int intExtra = 0;
        if (intent != null) {
            intExtra = intent.getIntExtra("content_variant", 0);
            stringExtra = intent.getStringExtra("attempt_id");
        }
        Context context = getContext();
        if (context != null) {
            TextView textViewA0D5 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fe9);
            if (textViewA0D5 != null) {
                textViewA0D5.setText(StringLocaleUtil.A00(C18N.A0t(context, 2132029613), "Messenger"));
            }
            ImageView imageView2 = (ImageView) view.findViewById(R.id._name_removed__res_0x7f0b0fe5);
            TextView textViewA0D6 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fea);
            TextView textViewA0D7 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fee);
            if (intExtra == 5) {
                if (imageView2 != null) {
                    imageView2.setImageResource(C01903.ic_icon_chat);
                }
                if (textViewA0D6 != null) {
                    ECK.A1L(context, textViewA0D6, 2132029599);
                }
                if (textViewA0D7 != null) {
                    i = 2132029592;
                    ECK.A1L(context, textViewA0D7, i);
                }
                imageView = (ImageView) view.findViewById(R.id._name_removed__res_0x7f0b0fe6);
                textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b0feb);
                textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fef);
                if (intExtra != 3 || intExtra == 4) {
                    if (imageView != null) {
                        imageView.setImageResource(C01903.ic_icon_chat);
                    }
                    if (textViewA0D != null) {
                        ECK.A1L(context, textViewA0D, 2132029602);
                    }
                    if (textViewA0D2 != null) {
                        i2 = 2132029596;
                        textViewA0D2.setText(StringLocaleUtil.A00(AbstractC165627oS.A14(context, "Messenger", i2), new Object[0]));
                    }
                    textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fec);
                    textViewA0D4 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0ff0);
                    if (textViewA0D3 != null) {
                        ECK.A1L(context, textViewA0D3, 2132029600);
                    }
                    if (intExtra != 3 || intExtra == 4 || intExtra == 5) {
                        if (textViewA0D4 != null) {
                            if (this.A00 == null) {
                                C18N.A1A();
                                throw C0RU.createAndThrow();
                            }
                            strA0f = C18O.A0f(context, C18N.A0v(C1CO.A03(), 72904346840334697L), 2132029593);
                            C24750yX.A0C(strA0f);
                            textViewA0D4.setText(StringLocaleUtil.A00(strA0f, new Object[0]));
                        }
                        TextView textViewA0D8 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fe7);
                        C273418w c273418wA0Q = AbstractC165607oQ.A0Q();
                        if (intExtra != 0) {
                            if (intExtra != 4) {
                                if (intExtra != 5) {
                                    if (textViewA0D8 != null) {
                                        ECK.A1L(context, textViewA0D8, 2132029606);
                                        i3 = 23;
                                        textViewA0D8.setOnClickListener(new GaD(i3, context, c273418wA0Q, this));
                                    }
                                } else if (textViewA0D8 != null) {
                                    ECK.A1L(context, textViewA0D8, 2132029605);
                                    i3 = 22;
                                    textViewA0D8.setOnClickListener(new GaD(i3, context, c273418wA0Q, this));
                                }
                            } else if (textViewA0D8 != null) {
                                ECK.A1L(context, textViewA0D8, 2132029604);
                                textViewA0D8.setClickable(false);
                                textViewA0D8.setTextColor(AnonymousClass523.A01(context, R.attr._name_removed__res_0x7f04048e));
                            }
                            TextView textViewA0D9 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0559);
                            if (intExtra == 0) {
                                if (intExtra != 5) {
                                    if (textViewA0D9 != null) {
                                        i4 = 2132029609;
                                        ECK.A1L(context, textViewA0D9, i4);
                                    }
                                } else if (textViewA0D9 != null) {
                                    i4 = 2132029608;
                                    ECK.A1L(context, textViewA0D9, i4);
                                }
                            } else if (textViewA0D9 != null) {
                                i4 = 2132029610;
                                ECK.A1L(context, textViewA0D9, i4);
                            }
                        } else {
                            if (textViewA0D8 != null) {
                                textViewA0D8.setText(Html.fromHtml(context.getResources().getString(2132029607)));
                                i3 = 21;
                                textViewA0D8.setOnClickListener(new GaD(i3, context, c273418wA0Q, this));
                            }
                            TextView textViewA0D92 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0559);
                            if (intExtra == 0) {
                            }
                        }
                    } else {
                        if (textViewA0D4 != null) {
                            strA0f = context.getString(2132029594);
                            C24750yX.A0C(strA0f);
                            textViewA0D4.setText(StringLocaleUtil.A00(strA0f, new Object[0]));
                        }
                        TextView textViewA0D82 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fe7);
                        C273418w c273418wA0Q2 = AbstractC165607oQ.A0Q();
                        if (intExtra != 0) {
                        }
                    }
                } else if (intExtra != 5) {
                    if (imageView != null) {
                        imageView.setImageResource(C01903.ic_icon_phone);
                    }
                    if (textViewA0D != null) {
                        ECK.A1L(context, textViewA0D, 2132029601);
                    }
                    if (textViewA0D2 != null) {
                        i2 = 2132029595;
                        textViewA0D2.setText(StringLocaleUtil.A00(AbstractC165627oS.A14(context, "Messenger", i2), new Object[0]));
                    }
                    textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fec);
                    textViewA0D4 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0ff0);
                    if (textViewA0D3 != null) {
                    }
                    if (intExtra != 3) {
                        if (textViewA0D4 != null) {
                        }
                        TextView textViewA0D822 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fe7);
                        C273418w c273418wA0Q22 = AbstractC165607oQ.A0Q();
                        if (intExtra != 0) {
                        }
                    }
                } else {
                    if (imageView != null) {
                        imageView.setImageResource(C01903.ic_icon_phone);
                    }
                    if (textViewA0D != null) {
                        ECK.A1L(context, textViewA0D, 2132029603);
                    }
                    if (textViewA0D2 != null) {
                        i2 = 2132029597;
                        textViewA0D2.setText(StringLocaleUtil.A00(AbstractC165627oS.A14(context, "Messenger", i2), new Object[0]));
                    }
                    textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fec);
                    textViewA0D4 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0ff0);
                    if (textViewA0D3 != null) {
                    }
                    if (intExtra != 3) {
                    }
                }
            } else {
                if (imageView2 != null) {
                    imageView2.setImageResource(C01903.ic_icon_phone);
                }
                if (textViewA0D6 != null) {
                    ECK.A1L(context, textViewA0D6, 2132029598);
                }
                if (textViewA0D7 != null) {
                    i = 2132029591;
                    ECK.A1L(context, textViewA0D7, i);
                }
                imageView = (ImageView) view.findViewById(R.id._name_removed__res_0x7f0b0fe6);
                textViewA0D = ECF.A0D(view, R.id._name_removed__res_0x7f0b0feb);
                textViewA0D2 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fef);
                if (intExtra != 3) {
                    if (imageView != null) {
                    }
                    if (textViewA0D != null) {
                    }
                    if (textViewA0D2 != null) {
                    }
                    textViewA0D3 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0fec);
                    textViewA0D4 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0ff0);
                    if (textViewA0D3 != null) {
                    }
                    if (intExtra != 3) {
                    }
                }
            }
        }
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0559);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new ViewOnClickListenerC34481GaB(stringExtra, this, 4));
        }
        View viewFindViewById2 = view.findViewById(R.id._name_removed__res_0x7f0b03de);
        if (viewFindViewById2 == null || activity == null) {
            return;
        }
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC34481GaB(stringExtra, activity, 5));
    }
}
