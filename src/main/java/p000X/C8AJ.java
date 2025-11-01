package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.facebook.xapp.messaging.threadview.renderer.audio.waveforms.AudioMessageWaveformsBubbleView;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.8AJ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8AJ extends AbstractC63432tz {
    public static final C6BA A0J = C6BA.A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;
    public C52052Sj A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6BA A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22258Aie A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GBm A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C137926d9 A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C207499t2 A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC22136AgM A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21908AcS A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C206619r1 A0E;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0I;

    public C8AJ() {
        super("AudioMessageWaveformsPlayerComponent");
        this.A05 = A0J;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C8AM();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        C148256vi c148256vi;
        if (c52052Sj.A02 == -1267288999) {
            AtomicReference atomicReference = ((C8AM) C1GB.A01(c52052Sj.A00).A00()).A00;
            C24750yX.A0G(atomicReference, 1);
            C8tG c8tG = (C8tG) atomicReference.get();
            if (c8tG != null && (c148256vi = c8tG.A0B) != null) {
                c148256vi.A03();
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A03;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x027a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws Resources.NotFoundException {
        GBm gBm;
        Integer num;
        AbstractC187088rA abstractC187088rAA0w;
        String str;
        GBm gBm2;
        C54003QlR c54003QlR;
        InterfaceC56007RuB interfaceC56007RuB;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C8AM c8am = (C8AM) anonymousClass260A0I.A00();
        C8tG c8tG = (C8tG) obj;
        FbUserSession fbUserSession = this.A02;
        C137926d9 c137926d9 = this.A09;
        InterfaceC21908AcS interfaceC21908AcS = this.A0D;
        boolean z = this.A0H;
        boolean z2 = this.A0I;
        GBm gBm3 = this.A08;
        InterfaceC875945w interfaceC875945w = this.A0A;
        MigColorScheme migColorScheme = this.A06;
        boolean z3 = this.A0F;
        ThreadKey threadKey = this.A04;
        InterfaceC22258Aie interfaceC22258Aie = this.A07;
        boolean z4 = this.A0G;
        int i = this.A00;
        int i2 = this.A01;
        C6BA c6ba = this.A05;
        InterfaceC22136AgM interfaceC22136AgM = this.A0C;
        C206619r1 c206619r1 = this.A0E;
        C207499t2 c207499t2 = this.A0B;
        AtomicReference atomicReference = c8am.A00;
        C24750yX.A0G(c8tG, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c137926d9, 3);
        C24750yX.A0G(interfaceC21908AcS, 4);
        C24750yX.A0G(gBm3, 7);
        C24750yX.A0G(interfaceC875945w, 8);
        C24750yX.A0G(migColorScheme, 9);
        C24750yX.A0G(threadKey, 11);
        C24750yX.A0G(c6ba, 16);
        C24750yX.A0G(atomicReference, 20);
        c8tG.setClipChildren(false);
        c8tG.setClipToPadding(false);
        c8tG.setId(R.id._name_removed__res_0x7f0b017a);
        atomicReference.set(c8tG);
        c8tG.A01 = threadKey;
        c8tG.A03 = migColorScheme;
        AudioMessageWaveformsBubbleView audioMessageWaveformsBubbleView = c8tG.A0P;
        audioMessageWaveformsBubbleView.A03 = migColorScheme;
        audioMessageWaveformsBubbleView.A08 = z3;
        c8tG.A06 = c137926d9;
        audioMessageWaveformsBubbleView.A05 = c137926d9;
        c8tG.A02 = c6ba;
        A7j a7j = new A7j(c8tG, fbUserSession, 14);
        audioMessageWaveformsBubbleView.A02 = a7j;
        audioMessageWaveformsBubbleView.A0G.setOnClickListener(a7j);
        C273418w c273418w = audioMessageWaveformsBubbleView.A0E;
        C273418w.A0G(c273418w);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343488536586221L)) {
            audioMessageWaveformsBubbleView.A0H.setOnClickListener(a7j);
        }
        audioMessageWaveformsBubbleView.setOnTouchListener(new A8D(c8tG, 2));
        audioMessageWaveformsBubbleView.A06 = new C8tJ(c8tG);
        audioMessageWaveformsBubbleView.setOnLongClickListener(new View.OnLongClickListener() { // from class: X.8um
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return view != null && view.showContextMenu();
            }
        });
        View.OnClickListener onClickListener = c8tG.A0I;
        C24750yX.A0G(onClickListener, 0);
        audioMessageWaveformsBubbleView.A01 = onClickListener;
        C273418w.A0G(c273418w);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343488536586221L);
        TextView textView = audioMessageWaveformsBubbleView.A0C;
        if (zAc4) {
            textView.setClickable(false);
        } else {
            textView.setOnClickListener(audioMessageWaveformsBubbleView.A01);
        }
        if (!interfaceC21908AcS.equals(c8tG.A0A)) {
            c8tG.A0A = interfaceC21908AcS;
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            C6BT c6bt = (C6BT) interfaceC164647mX;
            if (c6bt.A03) {
                audioMessageWaveformsBubbleView.A0A = true;
                AudioMessageWaveformsBubbleView.A00(audioMessageWaveformsBubbleView);
            }
            float f = c8tG.A00 % 100.0f;
            c8tG.A00 = f;
            c8tG.A06((long) (c6bt.A00 * (1.0f - (f / 100.0f))), f);
            WaveformData waveformData = c6bt.A02;
            if (waveformData != null) {
                ImmutableList immutableList = waveformData.A01;
                C24750yX.A0C(immutableList);
                if (immutableList.isEmpty()) {
                    audioMessageWaveformsBubbleView.A0I.A04(VoiceVisualizer.A0J, audioMessageWaveformsBubbleView.A0B);
                } else {
                    audioMessageWaveformsBubbleView.A0I.A04(immutableList, audioMessageWaveformsBubbleView.A0B);
                }
                audioMessageWaveformsBubbleView.A04.setVisibility(((AbstractC187088rA) interfaceC164647mX).B09(C6RK.A00) != null ? 0 : 8);
            }
        }
        if (z) {
            C8tG.A00(fbUserSession, c8tG);
        }
        c8tG.A0K.A00.get();
        if (C40701qF.A00(c8tG.getContext(), fbUserSession)) {
            C148256vi c148256vi = c8tG.A0B;
            if (c148256vi == null || (c54003QlR = c148256vi.A03) == null || (interfaceC56007RuB = c54003QlR.A02) == null || !interfaceC56007RuB.isPlaying()) {
                InterfaceC21908AcS interfaceC21908AcS2 = c8tG.A0A;
                if (interfaceC21908AcS2 != null && (abstractC187088rAA0w = AbstractC165607oQ.A0w(interfaceC21908AcS2)) != null && (str = abstractC187088rAA0w.A08) != null) {
                    FbUserSession fbUserSession2 = c8tG.A0J;
                    C137926d9 c137926d92 = c8tG.A06;
                    if (c137926d92 != null && c137926d92.A01(fbUserSession2) && (gBm2 = c8tG.A05) != null) {
                        gBm2.A01(fbUserSession2, str, C187118rD.A00(c8tG, 16));
                    }
                }
                num = C0RG.A0N;
            } else {
                num = C0RG.A01;
            }
            c8tG.A09(num);
        } else {
            String str2 = ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A08;
            C137926d9 c137926d93 = c8tG.A06;
            if (c137926d93 != null && c137926d93.A01(fbUserSession) && (gBm = c8tG.A05) != null) {
                gBm.A01(fbUserSession, str2, C187118rD.A00(c8tG, 16));
            }
        }
        c8tG.A07(new ColorDrawable(i), interfaceC21908AcS);
        FbUserSession fbUserSession3 = c8tG.A0J;
        C24750yX.A0G(fbUserSession3, 0);
        audioMessageWaveformsBubbleView.A00 = i2;
        AudioMessageWaveformsBubbleView.A00(audioMessageWaveformsBubbleView);
        VoiceVisualizer voiceVisualizer = audioMessageWaveformsBubbleView.A0I;
        voiceVisualizer.A03(i2);
        audioMessageWaveformsBubbleView.A0D.setTextColor(i2);
        textView.setTextColor(i2);
        C82S c82s = new C82S();
        int dimensionPixelSize = audioMessageWaveformsBubbleView.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
        C1289965x c1289965x = new C1289965x();
        c1289965x.A00(dimensionPixelSize);
        c82s.A06(new C1290065y(c1289965x));
        C273418w.A0G(c273418w);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343488536455148L)) {
            MigColorScheme migColorScheme2 = audioMessageWaveformsBubbleView.A03;
            if (migColorScheme2 == null) {
                throw AnonymousClass001.A0O();
            }
            c82s.A05(migColorScheme2.CsG(audioMessageWaveformsBubbleView.A08 ? EnumC44601xd.A0B : EnumC44601xd.A0A), false);
        } else {
            c82s.A05(audioMessageWaveformsBubbleView.A09 ? -1 : -16777216, false);
            c82s.setAlpha(audioMessageWaveformsBubbleView.A09 ? 255 : 51);
        }
        textView.setBackground(c82s);
        if (z4) {
            c8tG.A09(C0RG.A0Y);
        }
        c8tG.A09 = interfaceC22136AgM;
        c8tG.A0F = z2;
        c8tG.A04 = interfaceC22258Aie;
        c8tG.A0L.A00.get();
        c8tG.A0C = new C8tL(fbUserSession3, interfaceC22258Aie, voiceVisualizer);
        c8tG.A05 = gBm3;
        c8tG.A0D = c206619r1;
        c8tG.A08 = c207499t2;
        c8tG.A07 = interfaceC875945w;
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C8AM c8am = (C8AM) anonymousClass260A0I.A00();
        C8tG c8tG = (C8tG) obj;
        FbUserSession fbUserSession = this.A02;
        AtomicReference atomicReference = c8am.A00;
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(atomicReference, 3);
        if (c8tG != null) {
            C148256vi c148256vi = c8tG.A0B;
            if (c148256vi != null) {
                C54003QlR c54003QlR = c148256vi.A03;
                if (c54003QlR != null) {
                    c54003QlR.A0C(c148256vi.A02);
                }
                c148256vi.A05 = null;
            }
            AudioMessageWaveformsBubbleView audioMessageWaveformsBubbleView = c8tG.A0P;
            audioMessageWaveformsBubbleView.A02 = null;
            audioMessageWaveformsBubbleView.A0G.setOnClickListener(null);
            C273418w.A0G(audioMessageWaveformsBubbleView.A0E);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343488536586221L)) {
                audioMessageWaveformsBubbleView.A0H.setOnClickListener(null);
            }
            audioMessageWaveformsBubbleView.setOnTouchListener(null);
            audioMessageWaveformsBubbleView.A06 = null;
            audioMessageWaveformsBubbleView.setOnLongClickListener(null);
            audioMessageWaveformsBubbleView.A0H.setOnClickListener(null);
            c8tG.A09 = null;
            c8tG.A07 = null;
        }
        if (c8tG != null) {
            c8tG.A08 = null;
        }
        atomicReference.set(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C8AM) abstractC64162vT).A00 = new AtomicReference();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C8AJ c8aj = (C8AJ) c1gb;
                InterfaceC22258Aie interfaceC22258Aie = this.A07;
                InterfaceC22258Aie interfaceC22258Aie2 = c8aj.A07;
                if (interfaceC22258Aie != null) {
                    if (interfaceC22258Aie.equals(interfaceC22258Aie2)) {
                    }
                } else if (interfaceC22258Aie2 != null) {
                    return false;
                }
                C137926d9 c137926d9 = this.A09;
                C137926d9 c137926d92 = c8aj.A09;
                if (c137926d9 != null) {
                    if (!c137926d9.equals(c137926d92)) {
                        return false;
                    }
                } else if (c137926d92 != null) {
                    return false;
                }
                C206619r1 c206619r1 = this.A0E;
                C206619r1 c206619r12 = c8aj.A0E;
                if (c206619r1 != null) {
                    if (!c206619r1.equals(c206619r12)) {
                        return false;
                    }
                } else if (c206619r12 != null) {
                    return false;
                }
                if (this.A00 == c8aj.A00) {
                    MigColorScheme migColorScheme = this.A06;
                    MigColorScheme migColorScheme2 = c8aj.A06;
                    if (migColorScheme != null) {
                        if (!migColorScheme.equals(migColorScheme2)) {
                            return false;
                        }
                    } else if (migColorScheme2 != null) {
                        return false;
                    }
                    InterfaceC875945w interfaceC875945w = this.A0A;
                    InterfaceC875945w interfaceC875945w2 = c8aj.A0A;
                    if (interfaceC875945w != null) {
                        if (!interfaceC875945w.equals(interfaceC875945w2)) {
                            return false;
                        }
                    } else if (interfaceC875945w2 != null) {
                        return false;
                    }
                    FbUserSession fbUserSession = this.A02;
                    FbUserSession fbUserSession2 = c8aj.A02;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A01 == c8aj.A01 && this.A0F == c8aj.A0F && this.A0G == c8aj.A0G && this.A0H == c8aj.A0H) {
                        InterfaceC22136AgM interfaceC22136AgM = this.A0C;
                        InterfaceC22136AgM interfaceC22136AgM2 = c8aj.A0C;
                        if (interfaceC22136AgM != null) {
                            if (!interfaceC22136AgM.equals(interfaceC22136AgM2)) {
                                return false;
                            }
                        } else if (interfaceC22136AgM2 != null) {
                            return false;
                        }
                        C207499t2 c207499t2 = this.A0B;
                        C207499t2 c207499t22 = c8aj.A0B;
                        if (c207499t2 != null) {
                            if (!c207499t2.equals(c207499t22)) {
                                return false;
                            }
                        } else if (c207499t22 != null) {
                            return false;
                        }
                        InterfaceC21908AcS interfaceC21908AcS = this.A0D;
                        InterfaceC21908AcS interfaceC21908AcS2 = c8aj.A0D;
                        if (interfaceC21908AcS != null) {
                            if (!interfaceC21908AcS.equals(interfaceC21908AcS2)) {
                                return false;
                            }
                        } else if (interfaceC21908AcS2 != null) {
                            return false;
                        }
                        GBm gBm = this.A08;
                        GBm gBm2 = c8aj.A08;
                        if (gBm != null) {
                            if (!gBm.equals(gBm2)) {
                                return false;
                            }
                        } else if (gBm2 != null) {
                            return false;
                        }
                        ThreadKey threadKey = this.A04;
                        ThreadKey threadKey2 = c8aj.A04;
                        if (threadKey != null) {
                            if (!threadKey.equals(threadKey2)) {
                                return false;
                            }
                        } else if (threadKey2 != null) {
                            return false;
                        }
                        C6BA c6ba = this.A05;
                        C6BA c6ba2 = c8aj.A05;
                        if (c6ba != null) {
                            if (!c6ba.equals(c6ba2)) {
                                return false;
                            }
                        } else if (c6ba2 != null) {
                            return false;
                        }
                        if (this.A0I != c8aj.A0I) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new C8tG(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C8AJ c8aj = (C8AJ) c1gb;
        C8AJ c8aj2 = (C8AJ) c1gb2;
        InterfaceC21908AcS interfaceC21908AcS = c8aj == null ? null : c8aj.A0D;
        InterfaceC21908AcS interfaceC21908AcS2 = c8aj2 == null ? null : c8aj2.A0D;
        return interfaceC21908AcS == null || interfaceC21908AcS2 == null || !C24750yX.areEqual(c8aj2 != null ? Boolean.valueOf(c8aj2.A0G) : null, c8aj == null ? null : Boolean.valueOf(c8aj.A0G)) || !C24750yX.areEqual(((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).A08, ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS2).A00).A08);
    }
}
