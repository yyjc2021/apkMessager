package p000X;

/* loaded from: classes10.dex */
public final class Pif extends Enum implements AnonymousClass088 {
    public static final /* synthetic */ Pif[] A00;
    public static final Pif A01;
    public static final Pif A02;
    public final long mValue;

    static {
        Pif pif = new Pif("AIRBNB", 0, 0L);
        Pif pif2 = new Pif("AMAZON", 1, 1L);
        Pif pif3 = new Pif("BIBLE", 2, 2L);
        Pif pif4 = new Pif("BUZZFEED", 3, 3L);
        Pif pif5 = new Pif("CNN", 4, 4L);
        Pif pif6 = new Pif("DROPBOX", 5, 5L);
        Pif pif7 = new Pif("EBAY", 6, 6L);
        Pif pif8 = new Pif("FACEBOOK", 7, 7L);
        A01 = pif8;
        Pif pif9 = new Pif("FACEBOOKMARKETPLACE", 8, 26L);
        Pif pif10 = new Pif("GMAIL", 9, 8L);
        Pif pif11 = new Pif("GOOGLE", 10, 9L);
        Pif pif12 = new Pif("GROUPON", 11, 10L);
        Pif pif13 = new Pif("INDEED", 12, 11L);
        Pif pif14 = new Pif("INSTAGRAM", 13, 12L);
        A02 = pif14;
        Pif pif15 = new Pif("LINKEDIN", 14, 13L);
        Pif pif16 = new Pif("NYTIMES", 15, 14L);
        Pif pif17 = new Pif("OCULUS", 16, 27L);
        Pif pif18 = new Pif("OTHER", 17, 999L);
        Pif pif19 = new Pif("PINTEREST", 18, 15L);
        Pif pif20 = new Pif("REDDIT", 19, 16L);
        Pif pif21 = new Pif("SPOTIFY", 20, 17L);
        Pif pif22 = new Pif("THREADS", 21, 28L);
        Pif pif23 = new Pif("TWITTER", 22, 18L);
        Pif pif24 = new Pif("WALMART", 23, 19L);
        Pif pif25 = new Pif("WHATSAPP", 24, 20L);
        Pif pif26 = new Pif("WISH", 25, 21L);
        Pif pif27 = new Pif("YELP", 26, 22L);
        Pif pif28 = new Pif("YOUTUBE", 27, 23L);
        Pif pif29 = new Pif("ZILLOW", 28, 24L);
        Pif pif30 = new Pif("ZOOM", 29, 25L);
        Pif[] pifArr = new Pif[30];
        System.arraycopy(new Pif[]{pif, pif2, pif3, pif4, pif5, pif6, pif7, pif8, pif9, pif10, pif11, pif12, pif13, pif14, pif15, pif16, pif17, pif18, pif19, pif20, pif21, pif22, pif23, pif24, pif25, pif26, pif27}, 0, pifArr, 0, 27);
        System.arraycopy(new Pif[]{pif28, pif29, pif30}, 0, pifArr, 27, 3);
        A00 = pifArr;
    }

    public Pif(String str, int i, long j) {
        super(str, i);
        this.mValue = j;
    }

    public static Pif valueOf(String str) {
        return (Pif) Enum.valueOf(Pif.class, str);
    }

    public static Pif[] values() {
        return (Pif[]) A00.clone();
    }

    @Override // p000X.AnonymousClass088
    public /* bridge */ /* synthetic */ Object getValue() {
        return Long.valueOf(this.mValue);
    }
}
