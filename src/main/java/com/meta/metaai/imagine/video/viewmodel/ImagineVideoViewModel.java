package com.meta.metaai.imagine.video.viewmodel;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository$retry$1;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.datetime.TimeZone$Companion;
import p000X.AbstractC07270Ab;
import p000X.AbstractC12100Xa;
import p000X.AbstractC156507Vk;
import p000X.AbstractC18130li;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC41141Jcq;
import p000X.AbstractC42501to;
import p000X.AbstractC42631u1;
import p000X.AbstractC42681u7;
import p000X.AbstractC44809L6o;
import p000X.AbstractC54083QoE;
import p000X.AbstractC63382tr;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC99564kv;
import p000X.AbstractC99654l4;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass189;
import p000X.AnonymousClass473;
import p000X.C03R;
import p000X.C05A;
import p000X.C06T;
import p000X.C07290Ad;
import p000X.C07370Ao;
import p000X.C07380Ap;
import p000X.C07400Ar;
import p000X.C09O;
import p000X.C09a;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Am;
import p000X.C0B1;
import p000X.C0C4;
import p000X.C0Es;
import p000X.C0G6;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0VW;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C17970lO;
import p000X.C18960nH;
import p000X.C18B;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C22372AkY;
import p000X.C23940wd;
import p000X.C24220xP;
import p000X.C24750yX;
import p000X.C28997Dkn;
import p000X.C29026Dlo;
import p000X.C29056DmN;
import p000X.C2tq;
import p000X.C36447HTf;
import p000X.C36564HYr;
import p000X.C37450Hqr;
import p000X.C39012Iek;
import p000X.C39572IrM;
import p000X.C40320J9p;
import p000X.C40343JAm;
import p000X.C40932JYm;
import p000X.C41051JbM;
import p000X.C41052JbN;
import p000X.C41055JbQ;
import p000X.C41626Jkh;
import p000X.C41649Jl8;
import p000X.C41786JnX;
import p000X.C42034JuE;
import p000X.C42763KKk;
import p000X.C42764KKl;
import p000X.C43274Kc3;
import p000X.C43322KdP;
import p000X.C43327KdU;
import p000X.C43335Kdc;
import p000X.C43336Kdd;
import p000X.C43343Kdn;
import p000X.C43345Kdp;
import p000X.C43646Kiq;
import p000X.C43752Kka;
import p000X.C43754Kkc;
import p000X.C43760Kki;
import p000X.C43945Knt;
import p000X.C43946Knu;
import p000X.C43947Knv;
import p000X.C43986Kod;
import p000X.C43987Koe;
import p000X.C49831O0j;
import p000X.C4D0;
import p000X.C51764P1g;
import p000X.C52891PvD;
import p000X.C53569QOl;
import p000X.C53692QXa;
import p000X.C53733QZw;
import p000X.C53734QZx;
import p000X.C53763Qaa;
import p000X.C53897QiD;
import p000X.C53917Qif;
import p000X.C53936QjG;
import p000X.C54044Qmv;
import p000X.C5HX;
import p000X.C8RU;
import p000X.E47;
import p000X.EnumC39807IvE;
import p000X.EnumC39826IvX;
import p000X.EnumC39911Iwu;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC17500kW;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC44184KsS;
import p000X.InterfaceC60216UDy;
import p000X.InterfaceC880948m;
import p000X.InterfaceC89604Fx;
import p000X.InterfaceC90164Io;
import p000X.J91;
import p000X.J9T;
import p000X.JH9;
import p000X.JHA;
import p000X.JSN;
import p000X.JWO;
import p000X.JZY;
import p000X.K84;
import p000X.K85;
import p000X.K86;
import p000X.KHS;
import p000X.KO2;
import p000X.KO3;
import p000X.KO4;
import p000X.PfR;
import p000X.QQZ;
import p000X.QZ6;
import p000X.RBA;
import p000X.RBC;
import p000X.RBO;
import p000X.RBT;
import p000X.RKL;
import p000X.TIM;
import p000X.TSj;
import p000X.U5H;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class ImagineVideoViewModel extends AndroidViewModel {
    public C39012Iek A00;
    public ImagineVideoGeneration A01;
    public File A02;
    public InterfaceC880948m A03;
    public InterfaceC880948m A04;
    public boolean A05;
    public boolean A06;
    public File A07;
    public InterfaceC880948m A08;
    public boolean A09;
    public boolean A0A;
    public final Application A0B;
    public final AnonymousClass473 A0C;
    public final C41786JnX A0D;
    public final ImagineVideoRepository A0E;
    public final JWO A0F;
    public final ImagineVideoParams A0G;
    public final C40932JYm A0H;
    public final C0K4 A0I;
    public final C0K4 A0J;
    public final Function1 A0K;
    public final Function1 A0L;
    public final Function3 A0M;
    public final InterfaceC12030Wt A0N;
    public final C0WC A0O;
    public final InterfaceC12090Wz A0P;
    public final C0WF A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final C09a A0T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x038c A[PHI: r1 r2
      0x038c: PHI (r1v32 java.lang.String) = (r1v28 java.lang.String), (r1v34 java.lang.String) binds: [B:177:0x038a, B:171:0x037a] A[DONT_GENERATE, DONT_INLINE]
      0x038c: PHI (r2v9 com.meta.metaai.imagine.video.model.ImagineVideoResponse$Success) = 
      (r2v8 com.meta.metaai.imagine.video.model.ImagineVideoResponse$Success)
      (r2v10 com.meta.metaai.imagine.video.model.ImagineVideoResponse$Success)
     binds: [B:177:0x038a, B:171:0x037a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0399  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImagineVideoViewModel(Application application, AnonymousClass473 anonymousClass473, C41786JnX c41786JnX, ImagineVideoParams imagineVideoParams, Function1 function1, Function1 function12, Function3 function3) throws Exception {
        boolean z;
        boolean z2;
        Object value;
        C42034JuE c42034JuE;
        Float fValueOf;
        String str;
        ImagineVideoResponse.Success success;
        Uri uriFromFile;
        String str2;
        InterfaceC44184KsS interfaceC44184KsS;
        super(application);
        C24750yX.A0H(application, 1, imagineVideoParams);
        C18O.A1M(anonymousClass473, 3, function1);
        C24750yX.A0G(c41786JnX, 7);
        this.A0B = application;
        this.A0G = imagineVideoParams;
        this.A0C = anonymousClass473;
        this.A0L = function1;
        this.A0K = function12;
        this.A0M = function3;
        this.A0D = c41786JnX;
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(this);
        ImagineSource imagineSource = imagineVideoParams.A01;
        String str3 = imagineVideoParams.A0E;
        ImagineSharedNetworkService imagineSharedNetworkService = new ImagineSharedNetworkService();
        imagineSharedNetworkService.A00 = application;
        imagineSharedNetworkService.A02 = anonymousClass473;
        imagineSharedNetworkService.A03 = imagineSource;
        imagineSharedNetworkService.A04 = str3;
        Integer num = C0RG.A00;
        imagineSharedNetworkService.A01 = AbstractC99564kv.A00(application, anonymousClass473, num);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z3 = imagineVideoParams.A0K;
        boolean z4 = imagineVideoParams.A0L;
        ImagineVideoRepository imagineVideoRepository = new ImagineVideoRepository();
        imagineVideoRepository.A00 = application;
        imagineVideoRepository.A03 = anonymousClass473;
        imagineVideoRepository.A07 = viewModelScope;
        imagineVideoRepository.A05 = imagineSharedNetworkService;
        imagineVideoRepository.A04 = imagineSource;
        imagineVideoRepository.A06 = str3;
        imagineVideoRepository.A0I = z3;
        imagineVideoRepository.A0J = z4;
        imagineVideoRepository.A02 = AbstractC99564kv.A00(application, anonymousClass473, num);
        imagineVideoRepository.A01 = new C17970lO(new InterfaceC17960lN() { // from class: X.K53
            @Override // p000X.InterfaceC17960lN
            public final long now() {
                return SystemClock.uptimeMillis();
            }
        });
        KO4 ko4 = KO4.A00;
        C0VW c0vwA00 = AbstractC07270Ab.A00(ko4);
        imagineVideoRepository.A0B = c0vwA00;
        imagineVideoRepository.A0G = AbstractC22352AkD.A0z(c0vwA00);
        C0VW c0vwA002 = AbstractC07270Ab.A00(ko4);
        imagineVideoRepository.A09 = c0vwA002;
        imagineVideoRepository.A0E = AbstractC22352AkD.A0z(c0vwA002);
        C0VW c0vwA003 = AbstractC07270Ab.A00(ko4);
        imagineVideoRepository.A0C = c0vwA003;
        imagineVideoRepository.A0H = AbstractC22352AkD.A0z(c0vwA003);
        C0VW c0vwA004 = AbstractC07270Ab.A00(ko4);
        imagineVideoRepository.A0A = c0vwA004;
        imagineVideoRepository.A0F = AbstractC22352AkD.A0z(c0vwA004);
        C0VW c0vwA005 = AbstractC07270Ab.A00(null);
        imagineVideoRepository.A08 = c0vwA005;
        imagineVideoRepository.A0D = AbstractC22352AkD.A0z(c0vwA005);
        if (imagineVideoRepository.A0J && (interfaceC44184KsS = JHA.A00(imagineVideoRepository.A03).A00) != null) {
            while (!AbstractC22355AkG.A1a(interfaceC44184KsS, imagineVideoRepository.A0B)) {
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0E = imagineVideoRepository;
        this.A0H = new C40932JYm(application, imagineVideoParams.A00);
        C09a c09aA00 = C09a.A00();
        C24750yX.A0C(c09aA00);
        this.A0T = c09aA00;
        String str4 = imagineVideoParams.A0C;
        if (str4 == null || AbstractC18130li.A0Q(str4) || (str2 = imagineVideoParams.A06) == null) {
            z = true;
        } else {
            z = false;
            if (AbstractC18130li.A0Q(str2)) {
            }
        }
        this.A0S = z;
        Integer num2 = C0RG.A0C;
        this.A0I = AnonymousClass016.A00(num2, C43646Kiq.A00);
        boolean z5 = imagineVideoParams.A0I;
        C1BN.A0A();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A0R = !z5 ? !C18N.A1X(interfaceC90164IoA08, 36324217756341667L) : !C18N.A1X(interfaceC90164IoA08, 36324217756407204L);
        this.A0J = C43760Kki.A00(num2, this, 29);
        int iA07 = AbstractC36435HSq.A07(AbstractC36437HSs.A00(AbstractC22358AkJ.A0C(this.A0I)));
        String strA0t = C18N.A0t(application, 2132026557);
        String str5 = imagineVideoParams.A0A;
        if (str5 != null) {
            z2 = AbstractC18130li.A0Q(str5);
        }
        boolean z6 = imagineVideoParams.A0N;
        U5H u5h = U5H.A01;
        ArrayList arrayListA0u = AnonymousClass001.A0u(4);
        int i = 0;
        do {
            arrayListA0u.add(null);
            i++;
        } while (i < 4);
        InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(arrayListA0u);
        ArrayList arrayListA0u2 = AnonymousClass001.A0u(8);
        int i2 = 0;
        do {
            arrayListA0u2.add(null);
            i2++;
        } while (i2 < 8);
        InterfaceC60216UDy interfaceC60216UDyA002 = TSj.A00(arrayListA0u2);
        AbstractC22357AkI.A1Q(u5h, 8, interfaceC60216UDyA00);
        AbstractC36437HSs.A1V(interfaceC60216UDyA002, 15, num);
        C42034JuE c42034JuE2 = new C42034JuE();
        c42034JuE2.A0H = null;
        c42034JuE2.A0I = null;
        c42034JuE2.A0S = true;
        c42034JuE2.A03 = 0L;
        c42034JuE2.A01 = 0.0f;
        c42034JuE2.A0f = false;
        c42034JuE2.A00 = 0.0f;
        c42034JuE2.A0J = u5h;
        c42034JuE2.A02 = iA07;
        c42034JuE2.A0d = false;
        c42034JuE2.A0e = false;
        c42034JuE2.A0G = str5;
        c42034JuE2.A0L = interfaceC60216UDyA00;
        c42034JuE2.A06 = null;
        c42034JuE2.A0K = interfaceC60216UDyA002;
        c42034JuE2.A04 = null;
        c42034JuE2.A0O = true;
        c42034JuE2.A0Q = z2;
        c42034JuE2.A07 = strA0t;
        c42034JuE2.A0B = num;
        c42034JuE2.A0M = false;
        c42034JuE2.A09 = "";
        c42034JuE2.A08 = "";
        c42034JuE2.A0E = "";
        c42034JuE2.A0g = false;
        c42034JuE2.A0A = null;
        c42034JuE2.A0C = null;
        c42034JuE2.A0D = null;
        c42034JuE2.A0c = false;
        c42034JuE2.A0V = true;
        c42034JuE2.A0N = false;
        c42034JuE2.A0U = true;
        c42034JuE2.A0R = false;
        c42034JuE2.A0P = false;
        c42034JuE2.A0b = false;
        c42034JuE2.A0Y = false;
        c42034JuE2.A0X = false;
        c42034JuE2.A0Z = false;
        c42034JuE2.A0W = true;
        c42034JuE2.A0F = null;
        c42034JuE2.A0T = z6;
        c42034JuE2.A05 = null;
        c42034JuE2.A0a = false;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c42034JuE2);
        this.A0O = c0vwA11;
        C07290Ad c07290AdA0z = AbstractC22352AkD.A0z(c0vwA11);
        this.A0Q = c07290AdA0z;
        C07370Ao c07370AoA00 = C0Am.A00(num, 1, 0);
        this.A0N = c07370AoA00;
        this.A0P = new C07380Ap(null, c07370AoA00);
        this.A08 = new C2tq(null);
        this.A04 = new C2tq(null);
        this.A03 = new C2tq(null);
        this.A0F = new JWO();
        if (!this.A0G.A0L) {
            JSN jsnA00 = JHA.A00(this.A0C);
            jsnA00.A02 = null;
            jsnA00.A01 = null;
            jsnA00.A00 = null;
        }
        A03(this, imagineVideoRepository.A0G, 2);
        A03(this, imagineVideoRepository.A0D, 3);
        C0B1.A03(ViewModelKt.getViewModelScope(this), new AnonymousClass189((Function2) new C43343Kdn(this, 4), (InterfaceC17500kW) c07290AdA0z, 4));
        ImagineVideoParams.StartingAsset startingAsset = imagineVideoParams.A02;
        if (startingAsset instanceof ImagineVideoParams.StartingAsset.UserVideo) {
            AbstractC42681u7.A02(null, null, new C36564HYr(startingAsset, this, (InterfaceC09350Kg) null, 12), ViewModelKt.getViewModelScope(this), 3);
        } else if (startingAsset instanceof ImagineVideoParams.StartingAsset.VideoGenEnt) {
            A0E(this, ((ImagineVideoParams.StartingAsset.VideoGenEnt) startingAsset).A00);
        } else {
            if (!(startingAsset instanceof ImagineVideoParams.StartingAsset.UserImage)) {
                throw C18N.A16();
            }
            ImagineVideoParams.StartingAsset.UserImage userImage = (ImagineVideoParams.StartingAsset.UserImage) startingAsset;
            Integer num3 = imagineVideoParams.A04;
            Integer num4 = imagineVideoParams.A03;
            if (this instanceof C39572IrM) {
                C39572IrM c39572IrM = (C39572IrM) this;
                C24750yX.A0G(userImage, 1);
                Uri uri = userImage.A00;
                c39572IrM.A01 = uri;
                C0WC c0wc = c39572IrM.A0O;
                do {
                    value = c0wc.getValue();
                    c42034JuE = (C42034JuE) value;
                    fValueOf = null;
                    if (num3 != null) {
                        int iIntValue = num3.intValue();
                        if (num4 != null) {
                            fValueOf = Float.valueOf(iIntValue / num4.intValue());
                        }
                    }
                    str = null;
                } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, fValueOf, null, null, null, null, null, null, uri.toString(), null, null, null, 0.0f, 0.0f, 0, -33619969, 799, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, true)));
                if (c39572IrM.A0G.A0L && (c39572IrM.A0E.A0G.getValue() instanceof KO2)) {
                    AnonymousClass473 anonymousClass4732 = c39572IrM.A0C;
                    List list = JHA.A00(anonymousClass4732).A02;
                    if (list != null) {
                        Integer num5 = JHA.A00(anonymousClass4732).A01;
                        int iIntValue2 = num5 != null ? num5.intValue() : 0;
                        JWO jwo = c39572IrM.A0F;
                        List list2 = jwo.A01;
                        list2.clear();
                        list2.addAll(list);
                        jwo.A00 = iIntValue2;
                        ImagineVideoResponse imagineVideoResponseA00 = jwo.A00();
                        if (imagineVideoResponseA00 instanceof ImagineVideoResponse.Success) {
                            success = (ImagineVideoResponse.Success) imagineVideoResponseA00;
                            if (success != null && (string = success.A00.A04) != null) {
                                str = success.A00.A05;
                                A0G(c39572IrM, str, string);
                            }
                        } else {
                            success = null;
                        }
                        File file = ((ImagineVideoViewModel) c39572IrM).A02;
                        String string = (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString();
                        if (success != null) {
                        }
                        A0G(c39572IrM, str, string);
                    }
                } else {
                    ((ImagineVideoViewModel) c39572IrM).A03 = AbstractC22353AkE.A16(AbstractC42501to.A00, new C36564HYr(application, c39572IrM, (InterfaceC09350Kg) null, 11), ViewModelKt.getViewModelScope(c39572IrM));
                }
            } else {
                A0A(this);
            }
        }
        if (z6) {
            return;
        }
        A08(this);
        ImagineVideoRepository imagineVideoRepository2 = this.A0E;
        ImagineVideoRepository.A00();
        A03(this, imagineVideoRepository2.A0F, 5);
        A03(this, imagineVideoRepository2.A0E, 6);
        A03(this, imagineVideoRepository2.A0H, 7);
        AbstractC42681u7.A02(null, null, new C43335Kdc(this, null, 49), ViewModelKt.getViewModelScope(this), 3);
        A0H(this, true);
    }

    public static C37450Hqr A00(ImagineVideoViewModel imagineVideoViewModel) {
        return (C37450Hqr) imagineVideoViewModel.A0J.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Uri uri, ImagineVideoViewModel imagineVideoViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        File file;
        C53733QZw c53733QZwA00;
        Object value;
        Object value2;
        C42034JuE c42034JuE;
        File file2;
        Object value3;
        JZY jzy;
        Object value4;
        C42034JuE c42034JuE2;
        File file3;
        Object value5;
        ImagineVideoViewModel imagineVideoViewModel2 = imagineVideoViewModel;
        Object obj = uri;
        if (C28997Dkn.A00(37, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(imagineVideoViewModel2, interfaceC09350Kg, 37);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            imagineVideoViewModel2.A0A = true;
            file = imagineVideoViewModel2.A07;
            if (file == null) {
                Application application = imagineVideoViewModel2.A0B;
                String strA03 = C24750yX.A03(obj);
                c28997Dkn.A01 = imagineVideoViewModel2;
                c28997Dkn.A02 = obj;
                c28997Dkn.A00 = 1;
                C49831O0j c49831O0j = new C49831O0j(application);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(strA03);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    objA00 = null;
                } else {
                    AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                    objA00 = AbstractC42681u7.A00(c28997Dkn, C8RU.A01, new C29026Dlo(uriA04, c49831O0j, application, strA03, null, 19));
                }
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            imagineVideoViewModel2.A07 = file;
            c53733QZwA00 = AbstractC41141Jcq.A00(file);
            if (!A0I(c53733QZwA00, imagineVideoViewModel2, C24750yX.A03(Uri.fromFile(file)))) {
                long j = c53733QZwA00 != null ? c53733QZwA00.A07 : 0L;
                Float f = c53733QZwA00 != null ? new Float(C18N.A00(AbstractC41141Jcq.A01(c53733QZwA00).first) / AbstractC22356AkH.A04(AbstractC41141Jcq.A01(c53733QZwA00))) : null;
                C0WC c0wc = imagineVideoViewModel2.A0O;
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, null, null, null, f, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -33619969, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                if (j == 0) {
                    C18960nH.A0F("ImagineVideoViewModel", "Got video duration of 0");
                }
                if (j <= AbstractC22358AkJ.A0C(imagineVideoViewModel2.A0I) || !imagineVideoViewModel2.A0S || imagineVideoViewModel2.A0G.A0M) {
                    do {
                        value2 = c0wc.getValue();
                        c42034JuE = (C42034JuE) value2;
                        file2 = imagineVideoViewModel2.A07;
                    } while (!c0wc.AH4(value2, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, null, String.valueOf(file2 != null ? Uri.fromFile(file2) : null), null, null, null, null, null, 0.0f, 0.0f, 0, -7, 2047, 0L, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                    A0C(imagineVideoViewModel2, imagineVideoViewModel2.A07);
                } else {
                    C0K4 c0k4 = imagineVideoViewModel2.A0J;
                    C37450Hqr c37450Hqr = (C37450Hqr) c0k4.getValue();
                    C43987Koe c43987KoeA00 = C43987Koe.A00(obj, imagineVideoViewModel2, 29);
                    c37450Hqr.A05 = file;
                    c37450Hqr.A02 = j;
                    if (j == 0) {
                        C18960nH.A0E("VideoTrimmerViewModel", "Video duration is 0");
                        c43987KoeA00.invoke(null);
                    } else {
                        long j2 = c37450Hqr.A03;
                        float fCeil = (float) Math.ceil((j2 / 1000.0f) * 1.0f);
                        c37450Hqr.A01 = 0L;
                        c37450Hqr.A00 = Math.min(j, j2);
                        C0WC c0wc2 = c37450Hqr.A09;
                        do {
                            value3 = c0wc2.getValue();
                            jzy = (JZY) value3;
                        } while (!c0wc2.AH4(value3, JZY.A00(jzy.A04, jzy.A01, fCeil, jzy.A02, jzy.A03, false)));
                        InterfaceC880948m interfaceC880948m = c37450Hqr.A07;
                        if (interfaceC880948m != null) {
                            interfaceC880948m.ADv(null);
                        }
                        C4D0 c4d0 = c37450Hqr.A06;
                        AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                        c37450Hqr.A07 = AbstractC22353AkE.A16(C8RU.A01, new C43336Kdd(c43987KoeA00, c37450Hqr, file, (InterfaceC09350Kg) null, 24), c4d0);
                    }
                    C0B1.A03(ViewModelKt.getViewModelScope(imagineVideoViewModel2), AbstractC22355AkG.A0c(new C36564HYr(imagineVideoViewModel2, null, 16), ((C37450Hqr) c0k4.getValue()).A0A));
                    C43335Kdc.A04(imagineVideoViewModel2, ViewModelKt.getViewModelScope(imagineVideoViewModel2), 48);
                    do {
                        value4 = c0wc.getValue();
                        c42034JuE2 = (C42034JuE) value4;
                        file3 = imagineVideoViewModel2.A07;
                    } while (!c0wc.AH4(value4, C42034JuE.A00(null, null, null, c42034JuE2, null, null, null, null, null, null, null, null, String.valueOf(file3 != null ? Uri.fromFile(file3) : null), null, null, null, null, null, 0.0f, 0.0f, 0, -65539, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                    AnonymousClass473 anonymousClass473 = imagineVideoViewModel2.A0E.A03;
                    boolean zA05 = AbstractC99654l4.A05(anonymousClass473, "imagine_video_has_seen_trimmer_nux");
                    AbstractC99654l4.A03(anonymousClass473, "imagine_video_has_seen_trimmer_nux", true);
                    if (!zA05) {
                        C40932JYm c40932JYm = imagineVideoViewModel2.A0H;
                        EnumC39807IvE enumC39807IvE = EnumC39807IvE.A05;
                        Context context = c40932JYm.A00;
                        Integer numValueOf = Integer.valueOf((int) Math.floor(10000.0d / 1000.0d));
                        imagineVideoViewModel2.A0K(new C41626Jkh(enumC39807IvE, C42764KKl.A00, C18O.A0f(context, numValueOf, 2132026537), C18O.A0f(context, numValueOf, 2132026538), null, c40932JYm.A01, null));
                    }
                    A0H(imagineVideoViewModel2, false);
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        obj = c28997Dkn.A02;
        imagineVideoViewModel2 = (ImagineVideoViewModel) c28997Dkn.A01;
        C0AX.A01(objA00);
        file = (File) objA00;
        if (file == null) {
            C18960nH.A0E("ImagineVideoViewModel", "Failed to get input video file");
            C0WC c0wc3 = imagineVideoViewModel2.A0O;
            do {
                value5 = c0wc3.getValue();
            } while (!c0wc3.AH4(value5, C42034JuE.A00(null, null, null, (C42034JuE) value5, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -65537, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
            imagineVideoViewModel2.A0K(imagineVideoViewModel2.A0H.A01(C43754Kkc.A00(obj, imagineVideoViewModel2, 4)));
        } else {
            imagineVideoViewModel2.A07 = file;
            c53733QZwA00 = AbstractC41141Jcq.A00(file);
            if (!A0I(c53733QZwA00, imagineVideoViewModel2, C24750yX.A03(Uri.fromFile(file)))) {
            }
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final LinkedHashMap A02(ImagineVideoViewModel imagineVideoViewModel, Map map) {
        boolean zA1T;
        String str;
        int size;
        Map mapA0E = map;
        C0WF c0wf = imagineVideoViewModel.A0Q;
        if (AbstractC36435HSq.A1D(c0wf).A0f) {
            str = "video_clip_trim";
        } else if (AbstractC36435HSq.A1D(c0wf).A0I != null) {
            JWO jwo = imagineVideoViewModel.A0F;
            synchronized (jwo) {
                zA1T = C18O.A1T(jwo.A00);
            }
            str = !zA1T ? "video_response_view_screen" : imagineVideoViewModel.A01 != null ? "video_generation_progress_screen" : "imagine_video_editor";
        }
        EnumC39911Iwu enumC39911Iwu = EnumC39911Iwu.A06;
        ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
        C03R c03rA17 = C18N.A17(enumC39911Iwu, imagineVideoParams.A08);
        EnumC39911Iwu enumC39911Iwu2 = EnumC39911Iwu.A0D;
        ImagineSource imagineSource = imagineVideoParams.A01;
        String str2 = imagineVideoParams.A07;
        int iOrdinal = imagineSource.ordinal();
        C03R c03rA172 = C18N.A17(enumC39911Iwu2, ((iOrdinal == 78 || iOrdinal == 83) && str2 != null) ? str2 : imagineSource.name());
        EnumC39911Iwu enumC39911Iwu3 = EnumC39911Iwu.A05;
        if (str2 == null) {
            str2 = "";
        }
        C03R c03rA173 = C18N.A17(enumC39911Iwu3, str2);
        EnumC39911Iwu enumC39911Iwu4 = EnumC39911Iwu.A0C;
        String str3 = imagineVideoParams.A0B;
        if (str3 == null) {
            str3 = "";
        }
        C03R c03rA174 = C18N.A17(enumC39911Iwu4, str3);
        C03R c03rA175 = C18N.A17(EnumC39911Iwu.A02, imagineVideoParams.A05);
        C03R c03rA176 = C18N.A17(EnumC39911Iwu.A0H, imagineVideoParams.A0F);
        C03R c03rA177 = C18N.A17(EnumC39911Iwu.A08, String.valueOf(imagineVideoParams.A0I));
        C03R c03rA178 = C18N.A17(EnumC39911Iwu.A0F, str);
        EnumC39911Iwu enumC39911Iwu5 = EnumC39911Iwu.A0A;
        String str4 = imagineVideoParams.A09;
        C03R c03rA179 = C18N.A17(enumC39911Iwu5, str4 != null ? str4 : "");
        EnumC39911Iwu enumC39911Iwu6 = EnumC39911Iwu.A09;
        JWO jwo2 = imagineVideoViewModel.A0F;
        synchronized (jwo2) {
            size = jwo2.A01.size();
        }
        Map mapA0D = C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, C18N.A17(enumC39911Iwu6, String.valueOf(size)));
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        return C05A.A05(mapA0D, mapA0E);
    }

    public static void A03(ViewModel viewModel, InterfaceC17500kW interfaceC17500kW, int i) {
        C0B1.A03(ViewModelKt.getViewModelScope(viewModel), new AnonymousClass189((Function2) new C43343Kdn(viewModel, i), interfaceC17500kW, 4));
    }

    public static final void A04(C40320J9p c40320J9p, ImagineVideoViewModel imagineVideoViewModel) {
        if (c40320J9p != null) {
            C41786JnX c41786JnX = imagineVideoViewModel.A0D;
            boolean z = c40320J9p.A02;
            LinkedHashMap linkedHashMapA02 = A02(imagineVideoViewModel, c40320J9p.A01);
            ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
            c41786JnX.A04("VIDEO_UPLOAD", imagineVideoParams.A06, imagineVideoParams.A08, JH9.A00(imagineVideoParams), imagineVideoParams.A0B, linkedHashMapA02, z);
        }
    }

    public static final void A05(C40343JAm c40343JAm, ImagineVideoViewModel imagineVideoViewModel) {
        if (c40343JAm == null) {
            throw AnonymousClass001.A0L("Either prompt or promptPiece must be non-null");
        }
        InterfaceC44184KsS interfaceC44184KsS = (InterfaceC44184KsS) imagineVideoViewModel.A0E.A0G.getValue();
        String str = interfaceC44184KsS instanceof KO2 ? (String) ((KO2) interfaceC44184KsS).A00 : null;
        String strA0i = C18P.A0i();
        A06(c40343JAm, imagineVideoViewModel, null, str, strA0i);
        C41786JnX c41786JnX = imagineVideoViewModel.A0D;
        Integer num = C0RG.A0Y;
        ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
        String str2 = imagineVideoParams.A08;
        Integer num2 = C0RG.A0C;
        String str3 = c40343JAm.A02;
        c41786JnX.A02(num, num2, strA0i, null, str2, str3, str, "ImagineVideoViewModel", JH9.A00(imagineVideoParams), imagineVideoParams.A0B, A02(imagineVideoViewModel, C05A.A0D(C18N.A17(EnumC39911Iwu.A0B, ""), C18N.A17(EnumC39911Iwu.A0C, str3 != null ? str3 : ""))), true, true);
    }

    public static final void A06(C40343JAm c40343JAm, ImagineVideoViewModel imagineVideoViewModel, String str, String str2, String str3) {
        Object value;
        if (str == null && c40343JAm == null) {
            throw AnonymousClass001.A0L("Either prompt or promptPiece must be non-null");
        }
        C0WC c0wc = imagineVideoViewModel.A0O;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C42034JuE.A00(null, c40343JAm, null, (C42034JuE) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -1342242820, 1407, 0L, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false)));
        AbstractC42681u7.A02(null, C8RU.A01, new C43322KdP(imagineVideoViewModel, c40343JAm, str3, str, str2, (InterfaceC09350Kg) null, 2), AbstractC36435HSq.A1O(imagineVideoViewModel), 2);
    }

    public static final void A07(ImagineVideoResponse imagineVideoResponse, ImagineVideoViewModel imagineVideoViewModel, Throwable th, Function0 function0) {
        Object c0ak = imagineVideoResponse;
        if (imagineVideoResponse == null) {
            c0ak = new C0AK(th);
        }
        AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C43336Kdd(function0, imagineVideoViewModel, c0ak, (InterfaceC09350Kg) null, 23), AbstractC36435HSq.A1O(imagineVideoViewModel), 2);
    }

    public static final void A08(ImagineVideoViewModel imagineVideoViewModel) {
        InterfaceC880948m interfaceC880948mA03;
        imagineVideoViewModel.A08.ADv(null);
        boolean z = imagineVideoViewModel.A0G.A02 instanceof ImagineVideoParams.StartingAsset.UserImage;
        ImagineVideoRepository imagineVideoRepository = imagineVideoViewModel.A0E;
        C0WC c0wc = imagineVideoRepository.A09;
        if (z) {
            while (!c0wc.AH4(c0wc.getValue(), KO4.A00)) {
            }
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "I2V", "surface");
            ImagineSource imagineSource = imagineVideoRepository.A04;
            C06T.A00(c06tA0Q, imagineSource != null ? TIM.A00(imagineSource).toString() : null, AbstractC44809L6o.A00(520));
            C06T.A00(c06tA0Q, imagineVideoRepository.A06, "platform_surface_string_override");
            try {
                Object objA0s = AbstractC36438HSt.A0s(C41052JbN.class);
                C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoI2VSectionsQuery.BuilderForParams");
                K85 k85 = (K85) objA0s;
                GraphQlQueryParamSet.A00(c06tA0Q, k85.A01, "params");
                interfaceC880948mA03 = C0B1.A03(imagineVideoRepository.A07, AbstractC22355AkG.A0c(new C36564HYr(imagineVideoRepository, null, 6), new C18B(new C22372AkY(43, null), new C36447HTf(new C07400Ar(new ImagineVideoRepository$retry$1(null, C43752Kka.A00(k85.ACR(), imagineVideoRepository, 37), 5, 1500L)), 6))));
            } catch (Exception e) {
                if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                    throw e;
                }
                throw AnonymousClass001.A0U(e);
            }
        } else {
            while (!c0wc.AH4(c0wc.getValue(), KO4.A00)) {
            }
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, "VIDEO", "surface");
            try {
                Object objA0s2 = AbstractC36438HSt.A0s(C41055JbQ.class);
                C24750yX.A0K(objA0s2, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoSectionsQuery.BuilderForParams");
                K86 k86 = (K86) objA0s2;
                GraphQlQueryParamSet.A00(c06tA0Q2, k86.A01, "params");
                interfaceC880948mA03 = C0B1.A03(imagineVideoRepository.A07, AbstractC22355AkG.A0c(new C36564HYr(imagineVideoRepository, null, 7), new C18B(new C22372AkY(44, null), new C36447HTf(new C07400Ar(new ImagineVideoRepository$retry$1(null, C43752Kka.A00(k86.ACR(), imagineVideoRepository, 38), 5, 1500L)), 7))));
            } catch (Exception e2) {
                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InstantiationException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof NoSuchMethodException)) {
                    throw e2;
                }
                throw AnonymousClass001.A0U(e2);
            }
        }
        imagineVideoViewModel.A08 = interfaceC880948mA03;
    }

    public static final void A09(ImagineVideoViewModel imagineVideoViewModel) {
        ImagineVideoParams imagineVideoParams;
        String str;
        Object next;
        if (imagineVideoViewModel.A09 || (str = (imagineVideoParams = imagineVideoViewModel.A0G).A0B) == null) {
            return;
        }
        C0WF c0wf = imagineVideoViewModel.A0Q;
        if (AbstractC36435HSq.A1D(c0wf).A0f) {
            return;
        }
        InterfaceC60216UDy interfaceC60216UDy = AbstractC36435HSq.A1D(c0wf).A0L;
        if (!(interfaceC60216UDy instanceof Collection) || !interfaceC60216UDy.isEmpty()) {
            Iterator<E> it = interfaceC60216UDy.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    return;
                }
            }
        }
        if (imagineVideoViewModel.A0A) {
            return;
        }
        C24220xP c24220xP = new C24220xP(C09O.A07(C43946Knu.A00, C09O.A08(C43945Knt.A00, AbstractC12100Xa.A0H(AbstractC36435HSq.A1D(c0wf).A0L))));
        while (true) {
            if (!c24220xP.hasNext()) {
                next = null;
                break;
            } else {
                next = c24220xP.next();
                if (C24750yX.areEqual(((C40343JAm) ((C03R) next).second).A02, str)) {
                    break;
                }
            }
        }
        C03R c03r = (C03R) next;
        if (c03r != null) {
            J9T j9t = (J9T) c03r.first;
            C40343JAm c40343JAm = (C40343JAm) c03r.second;
            imagineVideoViewModel.A0M(j9t);
            imagineVideoViewModel.A0L(c40343JAm, true);
            imagineVideoViewModel.A09 = true;
            return;
        }
        if (imagineVideoParams.A0D != null) {
            C40932JYm c40932JYm = imagineVideoViewModel.A0H;
            EnumC39807IvE enumC39807IvE = EnumC39807IvE.A02;
            Context context = c40932JYm.A00;
            imagineVideoViewModel.A0K(new C41626Jkh(enumC39807IvE, C42764KKl.A00, context.getString(2132026570), context.getString(2132026569), null, c40932JYm.A01, null));
        }
    }

    public static final void A0A(ImagineVideoViewModel imagineVideoViewModel) {
        Object value;
        C42034JuE c42034JuE;
        String str;
        String string;
        Uri uriFromFile;
        imagineVideoViewModel.A01 = null;
        ImagineVideoResponse imagineVideoResponseA00 = imagineVideoViewModel.A0F.A00();
        ImagineVideoResponse.Success success = imagineVideoResponseA00 instanceof ImagineVideoResponse.Success ? (ImagineVideoResponse.Success) imagineVideoResponseA00 : null;
        C0WC c0wc = imagineVideoViewModel.A0O;
        do {
            value = c0wc.getValue();
            c42034JuE = (C42034JuE) value;
            if (success != null) {
                ImagineVideoGeneration imagineVideoGeneration = success.A00;
                str = imagineVideoGeneration.A05;
                string = imagineVideoGeneration.A04;
                if (string == null) {
                }
            } else {
                str = null;
            }
            File file = imagineVideoViewModel.A02;
            string = (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString();
        } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, str, string, null, null, null, null, null, 0.0f, 0.0f, 0, -201392132, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        imagineVideoViewModel.A0K(imagineVideoViewModel.A0H.A00(null));
    }

    public static final void A0B(ImagineVideoViewModel imagineVideoViewModel) {
        Object value;
        JZY jzy;
        Object objA0L;
        C37450Hqr c37450HqrA00 = A00(imagineVideoViewModel);
        C43947Knv c43947Knv = C43947Knv.A00;
        C43345Kdp c43345KdpA1L = AbstractC36435HSq.A1L(imagineVideoViewModel, 49);
        C43986Kod c43986KodA00 = C43986Kod.A00(imagineVideoViewModel, 25);
        long j = c37450HqrA00.A01;
        long j2 = c37450HqrA00.A00;
        C24750yX.A0G(c43947Knv, 2);
        File file = c37450HqrA00.A05;
        if (file == null) {
            C18960nH.A0E("VideoTrimmerViewModel", "Failed to get untrimmed video file");
            c43986KodA00.invoke(null);
            return;
        }
        C0WC c0wc = c37450HqrA00.A09;
        do {
            value = c0wc.getValue();
            jzy = (JZY) value;
        } while (!c0wc.AH4(value, JZY.A00(jzy.A04, jzy.A01, jzy.A00, jzy.A02, jzy.A03, true)));
        Application application = c37450HqrA00.application;
        C24750yX.A0K(application, AbstractC22351AkC.A00(13));
        C43987Koe c43987KoeA00 = C43987Koe.A00(c43986KodA00, c37450HqrA00, 31);
        C43987Koe c43987KoeA002 = C43987Koe.A00(c43345KdpA1L, c37450HqrA00, 32);
        C49831O0j c49831O0j = new C49831O0j(application);
        RBO rbo = new RBO();
        RBA rba = new RBA();
        RBT rbt = new RBT();
        ExecutorService executorServiceA01 = new C53917Qif(null).A01(C0RG.A01);
        RBC rbc = new RBC();
        C24750yX.A0G(application, 0);
        C53733QZw c53733QZwA00 = AbstractC41141Jcq.A00(file);
        if (c53733QZwA00 == null) {
            objA0L = AnonymousClass001.A0P("Failed to extract video metadata");
        } else {
            C03R c03rA01 = AbstractC41141Jcq.A01(c53733QZwA00);
            int iA04 = AbstractC22357AkI.A04(c03rA01);
            int iA042 = AbstractC22356AkH.A04(c03rA01);
            if (j < 0 || j2 <= 0) {
                objA0L = AnonymousClass001.A0L("Start and end times must be non-negative");
            } else if (j >= j2) {
                objA0L = AnonymousClass001.A0L("Start time must be before end time");
            } else {
                if (j == 0 && j2 >= c53733QZwA00.A07) {
                    c43987KoeA002.invoke(file);
                    return;
                }
                long j3 = c53733QZwA00.A07;
                if (j >= j3 || j2 > j3) {
                    objA0L = AnonymousClass001.A0L("Start and end times must be within the duration of the video");
                } else {
                    C53734QZx c53734QZxA06 = AbstractC54083QoE.A06(application, file, null, iA04, iA042, true, true);
                    if (c53734QZxA06 != null) {
                        C53897QiD c53897QiD = new C53897QiD(file);
                        c53897QiD.A03 = new C51764P1g(TimeUnit.MILLISECONDS, j, j2);
                        C52891PvD c52891PvDA00 = c53897QiD.A00();
                        C53763Qaa c53763Qaa = new C53763Qaa();
                        AbstractC36438HSt.A1U(c53763Qaa, new C53936QjG(PfR.A05, 0L), c52891PvDA00);
                        if (c53733QZwA00.A0M) {
                            AbstractC36438HSt.A1U(c53763Qaa, new C53936QjG(PfR.A02, 0L), c52891PvDA00);
                        }
                        C54044Qmv c54044Qmv = new C54044Qmv(c53763Qaa);
                        C53692QXa c53692QXa = new C53692QXa();
                        c53692QXa.A0A = c54044Qmv;
                        KHS khs = new KHS();
                        khs.A01 = c43987KoeA00;
                        khs.A02 = c43947Knv;
                        khs.A00 = c43987KoeA002;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c53692QXa.A09 = khs;
                        c53692QXa.A08 = c53734QZxA06;
                        QZ6 qz6 = new QZ6(c53692QXa);
                        C53569QOl c53569QOl = new C53569QOl();
                        c53569QOl.A00 = application;
                        c53569QOl.A0C = qz6;
                        c53569QOl.A07 = c49831O0j;
                        c53569QOl.A0A = rbo;
                        c53569QOl.A08 = rba;
                        c53569QOl.A0B = rbt;
                        c53569QOl.A0E = executorServiceA01;
                        c53569QOl.A09 = rbc;
                        AbstractC54083QoE.A02(c53569QOl.A00());
                        return;
                    }
                    objA0L = AnonymousClass001.A0P("Failed to get media transcode params");
                }
            }
        }
        c43987KoeA00.invoke(objA0L);
    }

    public static final void A0C(ImagineVideoViewModel imagineVideoViewModel, File file) {
        Object value;
        C42034JuE c42034JuE;
        Object value2;
        C42034JuE c42034JuE2;
        File file2;
        Uri uriFromFile;
        imagineVideoViewModel.A0A = false;
        imagineVideoViewModel.A02 = file;
        ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
        if (imagineVideoParams.A0N) {
            if (file == null) {
                A07(null, imagineVideoViewModel, new FileNotFoundException("Finished trim-only flow without a trimmed video"), null);
                return;
            }
            ImagineVideoResponse.TrimResult trimResult = new ImagineVideoResponse.TrimResult();
            trimResult.A00 = file;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A07(trimResult, imagineVideoViewModel, new CancellationException("Finish without response"), null);
            return;
        }
        C0WC c0wc = imagineVideoViewModel.A0O;
        do {
            value = c0wc.getValue();
            c42034JuE = (C42034JuE) value;
            String str = imagineVideoParams.A0A;
            if (str != null) {
                AbstractC18130li.A0Q(str);
            }
        } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -1025, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        if (imagineVideoViewModel.A0S) {
            A0D(imagineVideoViewModel, imagineVideoViewModel.A02);
            if (C24750yX.areEqual(file, imagineVideoViewModel.A07) || file == null) {
                return;
            }
            C36564HYr.A00(file, imagineVideoViewModel, ViewModelKt.getViewModelScope(imagineVideoViewModel), 13);
            return;
        }
        do {
            value2 = c0wc.getValue();
            c42034JuE2 = (C42034JuE) value2;
            file2 = imagineVideoViewModel.A02;
        } while (!c0wc.AH4(value2, C42034JuE.A00(null, null, null, c42034JuE2, null, null, null, null, null, null, null, null, (file2 == null || (uriFromFile = Uri.fromFile(file2)) == null) ? null : uriFromFile.toString(), null, null, null, null, null, 0.0f, 0.0f, 0, -65575, 2047, 0L, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        A00(imagineVideoViewModel).A01();
    }

    public static final void A0D(ImagineVideoViewModel imagineVideoViewModel, File file) {
        Object value;
        if (file == null) {
            imagineVideoViewModel.A0K(imagineVideoViewModel.A0H.A01(AbstractC36435HSq.A1M(imagineVideoViewModel, 30)));
            return;
        }
        if (file.length() >= 409600000) {
            imagineVideoViewModel.A05 = true;
            C40932JYm c40932JYm = imagineVideoViewModel.A0H;
            EnumC39807IvE enumC39807IvE = EnumC39807IvE.A02;
            Context context = c40932JYm.A00;
            imagineVideoViewModel.A0K(new C41626Jkh(enumC39807IvE, C42764KKl.A00, context.getString(2132026548), context.getString(2132026543, AnonymousClass001.A1Z((int) Math.floor(4.096E8d / 1000000.0d))), null, c40932JYm.A01, null));
            C0WC c0wc = imagineVideoViewModel.A0O;
            do {
                value = c0wc.getValue();
            } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -65537, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
            return;
        }
        if (file.exists()) {
            imagineVideoViewModel.A03 = AbstractC22353AkE.A16(C8RU.A01, new C36564HYr(file, imagineVideoViewModel, (InterfaceC09350Kg) null, 18), AbstractC36435HSq.A1O(imagineVideoViewModel));
            return;
        }
        Integer num = C0RG.A00;
        Map mapA0x = C18O.A0x(EnumC39911Iwu.A0K, "Could not start upload. Video file does not exist");
        boolean zA1W = AbstractC93744aC.A1W(num);
        C40320J9p c40320J9p = new C40320J9p();
        c40320J9p.A00 = num;
        c40320J9p.A02 = zA1W;
        c40320J9p.A01 = mapA0x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04(c40320J9p, imagineVideoViewModel);
        A07(null, imagineVideoViewModel, new FileNotFoundException("Video file does not exist"), null);
    }

    public static final void A0E(ImagineVideoViewModel imagineVideoViewModel, String str) throws Exception {
        imagineVideoViewModel.A04.ADv(null);
        ImagineVideoRepository imagineVideoRepository = imagineVideoViewModel.A0E;
        C24750yX.A0G(str, 0);
        try {
            Object objA0s = AbstractC36438HSt.A0s(C41051JbM.class);
            C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoGenerationStatusQuery.BuilderForVideoId");
            K84 k84 = (K84) objA0s;
            k84.A01.A06("videoId", str);
            InterfaceC89604Fx interfaceC89604FxACR = k84.ACR();
            interfaceC89604FxACR.setFreshCacheAgeMs(0L);
            interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
            imagineVideoViewModel.A04 = C0B1.A03(imagineVideoRepository.A07, new AnonymousClass189((Function2) new C36564HYr(imagineVideoRepository, null, 9), (InterfaceC17500kW) new C18B(new C22372AkY(46, null), new AnonymousClass189((Function2) new C43335Kdc(42, null), (InterfaceC17500kW) new AnonymousClass189(new C29056DmN(null), new C36447HTf(C0G6.A01(new C43327KdU(null, C43752Kka.A00(interfaceC89604FxACR, imagineVideoRepository, 39))), 8), 0), 4)), 4));
            ImagineVideoRepository.A00();
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    public static final void A0F(ImagineVideoViewModel imagineVideoViewModel, String str, String str2) {
        C39012Iek c39012Iek = new C39012Iek(new E47(3, imagineVideoViewModel, null, false));
        if (imagineVideoViewModel.A00 == null) {
            imagineVideoViewModel.A00 = c39012Iek;
            C23940wd.A04(imagineVideoViewModel.A0B, c39012Iek);
        }
        C41649Jl8 c41649Jl8 = C41649Jl8.A00;
        Application application = imagineVideoViewModel.A0B;
        EnumC39826IvX enumC39826IvX = EnumC39826IvX.A07;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("meta_ai_video_restyle_");
        C5HX c5hxA00 = AbstractC156507Vk.A00();
        TimeZone$Companion timeZone$Companion = QQZ.Companion;
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        C24750yX.A0C(zoneIdSystemDefault);
        try {
            c41649Jl8.A00(application, enumC39826IvX, str2, str, AnonymousClass001.A0b(new RKL(LocalDateTime.ofInstant(c5hxA00.A00, TimeZone$Companion.A00(zoneIdSystemDefault).A00)), sbA0k));
        } catch (DateTimeException e) {
            throw new C43274Kc3(e);
        }
    }

    public static final void A0G(ImagineVideoViewModel imagineVideoViewModel, String str, String str2) {
        Object value;
        ImagineVideoParams.StartingAsset.UserImage userImage;
        Uri uri;
        ImagineVideoParams.StartingAsset startingAsset = imagineVideoViewModel.A0G.A02;
        String string = null;
        if ((startingAsset instanceof ImagineVideoParams.StartingAsset.UserImage) && (userImage = (ImagineVideoParams.StartingAsset.UserImage) startingAsset) != null && (uri = userImage.A00) != null) {
            string = uri.toString();
        }
        C0WC c0wc = imagineVideoViewModel.A0O;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, null, null, null, null, null, null, null, str, str2, null, string, null, null, null, 0.0f, 0.0f, 0, -1543569412, 1890, 0L, false, false, false, false, false, false, true, true, false, true, false, true, true, true, false, false)));
    }

    public static final void A0H(ImagineVideoViewModel imagineVideoViewModel, boolean z) {
        C41786JnX c41786JnX = imagineVideoViewModel.A0D;
        ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
        c41786JnX.A05(JH9.A00(imagineVideoParams), imagineVideoParams.A0B, imagineVideoParams.A08, A02(imagineVideoViewModel, null), z);
    }

    public static final boolean A0I(C53733QZw c53733QZw, ImagineVideoViewModel imagineVideoViewModel, String str) {
        Object value;
        if (c53733QZw == null || c53733QZw.A06 != 0) {
            return false;
        }
        C18960nH.A0F("ImagineVideoViewModel", "Got video bitrate of 0");
        imagineVideoViewModel.A03.ADv(null);
        C0WC c0wc = imagineVideoViewModel.A0O;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, null, null, null, null, null, null, null, null, str, null, null, null, null, null, 0.0f, 0.0f, 0, -65539, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        C40932JYm c40932JYm = imagineVideoViewModel.A0H;
        EnumC39807IvE enumC39807IvE = EnumC39807IvE.A02;
        Context context = c40932JYm.A00;
        imagineVideoViewModel.A0K(new C41626Jkh(enumC39807IvE, C42763KKk.A00, context.getString(2132026548), context.getString(2132026547), null, c40932JYm.A01, null));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0J() {
        Application application;
        int i;
        String string;
        boolean z;
        Object value;
        KO2 ko2;
        ImagineVideoRepository imagineVideoRepository = this.A0E;
        InterfaceC44184KsS interfaceC44184KsS = (InterfaceC44184KsS) imagineVideoRepository.A0G.getValue();
        imagineVideoRepository.A0F.getValue();
        String str = (!(interfaceC44184KsS instanceof KO2) || (ko2 = (KO2) interfaceC44184KsS) == null) ? null : (String) ko2.A00;
        InterfaceC44184KsS interfaceC44184KsS2 = (InterfaceC44184KsS) imagineVideoRepository.A0G.getValue();
        if (this.A05) {
            application = this.A0B;
            string = application.getString(2132026564, AnonymousClass001.A1Z((int) Math.floor(4.096E8d / 1000000.0d)));
        } else {
            if (interfaceC44184KsS2 instanceof KO3) {
                application = this.A0B;
                i = 2132026555;
            } else if ((this.A0S && (interfaceC44184KsS2 instanceof KO4)) || ((interfaceC44184KsS2 instanceof KO2) && AbstractC18130li.A0Q((CharSequence) ((KO2) interfaceC44184KsS2).A00))) {
                application = this.A0B;
                i = 2132026563;
            } else {
                application = this.A0B;
                i = 2132026565;
            }
            string = application.getString(i);
        }
        C24750yX.A0C(string);
        if (str == null || AbstractC18130li.A0Q(str)) {
            z = this.A0S ? false : true;
        }
        int i2 = 2132026557;
        C18N.A0t(application, 2132026557);
        if (this.A0S && (interfaceC44184KsS instanceof KO4)) {
            i2 = 2132026566;
        }
        String strA0t = C18N.A0t(application, i2);
        C0WC c0wc = this.A0O;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, strA0t, "", string, null, C0RG.A0C, null, null, null, null, "", null, null, null, null, 0.0f, 0.0f, 0, -33292289, 2047, 0L, false, false, false, false, false, z, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A0K(C41626Jkh c41626Jkh) {
        C24750yX.A0G(c41626Jkh, 0);
        InterfaceC12030Wt interfaceC12030Wt = this.A0N;
        J91 j91 = new J91();
        j91.A00 = c41626Jkh;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC12030Wt.DG3(j91);
    }

    public void A0L(C40343JAm c40343JAm, boolean z) {
        Object value;
        Object value2;
        C42034JuE c42034JuE;
        C40343JAm c40343JAm2;
        if (this instanceof C39572IrM) {
            C24750yX.A0G(c40343JAm, 0);
            if (!(this.A0E.A0G.getValue() instanceof KO4)) {
                A05(c40343JAm, this);
                return;
            }
            C0WC c0wc = this.A0O;
            do {
                value2 = c0wc.getValue();
                c42034JuE = (C42034JuE) value2;
                c40343JAm2 = null;
                if (z) {
                    c40343JAm2 = c40343JAm;
                }
            } while (!c0wc.AH4(value2, C42034JuE.A00(c40343JAm2, c40343JAm, null, c42034JuE, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -98305, 1535, 0L, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false)));
            return;
        }
        C24750yX.A0G(c40343JAm, 0);
        ImagineVideoParams imagineVideoParams = this.A0G;
        if (imagineVideoParams.A0M) {
            String str = c40343JAm.A02;
            String str2 = c40343JAm.A01;
            C18P.A1I(str, str2);
            ImagineVideoResponse.SelectPromptPieceResult selectPromptPieceResult = new ImagineVideoResponse.SelectPromptPieceResult();
            selectPromptPieceResult.A01 = str;
            selectPromptPieceResult.A00 = str2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A07(selectPromptPieceResult, this, new CancellationException("Finish without response"), null);
            return;
        }
        ImagineVideoRepository.A00();
        C36564HYr.A00(c40343JAm, this, ViewModelKt.getViewModelScope(this), 17);
        if (z) {
            C0WC c0wc2 = this.A0O;
            do {
                value = c0wc2.getValue();
            } while (!c0wc2.AH4(value, C42034JuE.A00(c40343JAm, null, null, (C42034JuE) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -32769, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        }
        C41786JnX c41786JnX = this.A0D;
        Integer num = C0RG.A0N;
        String str3 = imagineVideoParams.A06;
        if (str3 == null) {
            str3 = imagineVideoParams.A08;
        }
        c41786JnX.A02(num, num, str3, null, imagineVideoParams.A08, c40343JAm.A02, null, "ImagineVideoViewModel", JH9.A00(imagineVideoParams), imagineVideoParams.A0B, A02(this, null), false, true);
    }

    public final void A0M(J9T j9t) {
        Object value;
        C42034JuE c42034JuE;
        C24750yX.A0G(j9t, 0);
        C0WC c0wc = this.A0O;
        do {
            value = c0wc.getValue();
            c42034JuE = (C42034JuE) value;
            c42034JuE.A0L.indexOf(j9t);
        } while (!c0wc.AH4(value, C42034JuE.A00(null, null, j9t, c42034JuE, null, null, null, null, null, null, null, null, null, null, null, null, null, TSj.A00(j9t.A01), 0.0f, 0.0f, 0, -25089, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A0N(Function0 function0) {
        C24750yX.A0G(function0, 1);
        JWO jwo = this.A0F;
        jwo.A00();
        C41786JnX c41786JnX = this.A0D;
        Integer num = C0RG.A01;
        ImagineVideoParams imagineVideoParams = this.A0G;
        String str = imagineVideoParams.A08;
        c41786JnX.A02(num, num, str, null, str, null, null, "ImagineVideoViewModel", JH9.A00(imagineVideoParams), imagineVideoParams.A0B, A02(this, null), false, true);
        if (imagineVideoParams.A0K) {
            ImagineVideoRepository imagineVideoRepository = this.A0E;
            if (imagineVideoRepository.A0I) {
                JHA.A00(imagineVideoRepository.A03).A00 = (InterfaceC44184KsS) imagineVideoRepository.A0B.getValue();
            }
            AnonymousClass473 anonymousClass473 = this.A0C;
            JHA.A00(anonymousClass473).A02 = jwo.A01;
            JHA.A00(anonymousClass473).A01 = Integer.valueOf(jwo.A00);
        }
        A07(jwo.A00(), this, new CancellationException("Finish without response"), function0);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        C37450Hqr c37450HqrA00 = A00(this);
        InterfaceC880948m interfaceC880948m = c37450HqrA00.A07;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        c37450HqrA00.A07 = null;
        c37450HqrA00.A05 = null;
    }
}
