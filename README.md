# CaisseFacile (Mon Cahier de Commerce) 📱💼

**CaisseFacile** est une application mobile Android moderne, développée en **Jetpack Compose** et **Kotlin**, conçue spécifiquement pour les commerçants de proximité. Elle permet de suivre en temps réel les ventes, les dépenses, les bénéfices, la gestion des stocks et les rapports financiers, avec une interface intuitive et fidèle aux standards professionnels.

---

## 🚀 Fonctionnalités Clés

1. **Tableau de Bord (Accueil)** :
   - Suivi en temps réel du *Bénéfice du jour*, du *Total des ventes* et du *Total des dépenses*.
   - Accès rapide aux opérations récentes avec détails et historique complet.
   - Badge de notifications interactif pour les alertes de stock bas.

2. **Gestion des Ventes** :
   - Catalogue initialisé avec **15 produits de référence** (savon, sucre, huile, riz, lait, farine, etc.).
   - Saisie rapide des quantités via des boutons `-` / `+` ou **en tapant directement le chiffre souhaité au clavier**.
   - Calcul automatique du total et génération de factures (ex: `F-0001`, `F-0002`).

3. **Gestion des Dépenses** :
   - Enregistrement facile des dépenses quotidiennes (montant, motif, date).

4. **Gestion des Stocks** :
   - Suivi des quantités en stock avec alertes visuelles pour les produits en stock bas.
   - Possibilité d'ajouter de nouveaux produits, de recharger le stock existant ou de modifier / supprimer les informations d'un produit.

5. **Rapports Financiers & Statistiques** :
   - Filtres fonctionnels par **Jour**, **Semaine** et **Mois**.
   - **Sélecteur de date interactif** permettant d'obtenir le rapport et l'historique pour **n'importe quel jour personnalisé**.

6. **Persistance des Données & Sécurité** :
   - Stockage local persistant (sérialisation JSON dans le stockage interne de l'appareil) : **les données sont conservées même après la fermeture de l'application**.
   - Conformité totale à la vie privée : **toutes les données sont automatiquement et intégralement supprimées par le système Android si l'application est désinstallée**.

---

## 🛠️ Stack Technique

- **Langage** : Kotlin
- **UI Toolkit** : Jetpack Compose & Material 3
- **Architecture** : MVVM (Model-View-ViewModel)
- **Persistance** : SharedPreferences & JSON (sans dépendance externe lourde)
- **Environnement** : Android Studio

---

## 📁 Structure du Projet

```text
com.example.controlecontinu/
│
├── model/                  # Classes de données (Product, Transaction, SaleItem, etc.)
├── viewmodel/              # Logique métier et gestion d'état (CommerceViewModel)
└── ui/
    ├── Components/         # Composants réutilisables (Bouton, Entete, CarteTotal, BarreNavigation, etc.)
    ├── screens/            # Écrans de l'application (Home, Vente, Depense, Stock, Rapport, ModifierProduit, etc.)
    └── theme/              # Thème, couleurs et typographie Material 3
```

---

## 📦 Installation & Exécution

1. Ouvrez le projet dans **Android Studio**.
2. Synchronisez les dépendances Gradle (`Sync Project with Gradle Files`).
3. Connectez un appareil Android via USB ou lancez un émulateur.
4. Cliquez sur le bouton **Run** (Flèche verte) pour compiler et déployer l'application.
